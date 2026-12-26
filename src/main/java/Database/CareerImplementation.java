package Database;

import DataAccessObjects.CareerDAO;
import Session.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class CareerImplementation implements CareerDAO {
    private final Connection ds = Database.getConnection();


    /* Career Advisor Controls */
    @Override
    public boolean RegisterAdvisor(CareerAdvisor cad){
        String query = """
                INSERT INTO CareerAdvisors
                (username, password)
                VALUES (?, ?)
                """ ;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setString(1, cad.getUsername());
            ps.setString(2, cad.getPassword());
            ps.executeUpdate();
            return true;
        } catch (SQLException e){
            System.err.println("Failed to register new Advisor: " + e.getMessage());
            return false;
        }
    }
    @Override
    public boolean DeleteAdvisor(int AID) {
        try (PreparedStatement ps = ds.prepareStatement("DELETE FROM CareerAdvisors WHERE AID = ?")) {
            ps.setInt(1, AID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Failed to delete Advisor: " + e.getMessage());
            return false;
        }
    }

    public CareerAdvisor findCareerAdvisor(String username, String password) {
        String query = """
                SELECT AID, username, password, role FROM CareerAdvisors WHERE username = ? AND password = ?
                """;

        try (PreparedStatement ps = ds.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, password);   // should not exist
            // for simplicity and scale of this project the password is checked directly

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new CareerAdvisor(
                            rs.getInt("AID"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("role")
                    ); // Weak Point as Password is checked Directly
                }
            }
        } catch (SQLException e) {
            System.err.println("Error trying to Login Advisor: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Student> loadAllStudents(){
        List<Student> students = new ArrayList<>();
        String query = "SELECT SID,name,gender,dob,address,username,password,role FROM Students ORDER BY name";
        try (PreparedStatement ps = ds.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                students.add(buildStudent(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
        return students;
    }


    /* Career Profile Editor Controls */


    public int createCareerProfile(Career career) {
        String query = """
                INSERT INTO CareerProfiles
                (name, description, profile)
                VALUES (?, ?, ?)
                RETURNING CID
                """;
        try {
            ds.setAutoCommit(false);
            int cid;
            try (PreparedStatement ps = ds.prepareStatement(query)) {
                ps.setString(1, career.getCareerName());
                ps.setString(2, career.getCareerDescription());
                ps.setString(3, career.getCareerProf());
                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    cid = rs.getInt(1);
                }
            }
            saveRequirements(cid, career.getRequirements());
            ds.commit();
            return cid;
        } catch (SQLException e) {
            rollbackQuietly();
            System.err.println("Failed to Create a Career Profile: " + e.getMessage());
            return -1;
        } finally {
            restoreAutoCommit();
        }
    }

    @Override
    public boolean updateCareerProfile(Career career) {
        String query = """
                UPDATE CareerProfiles
                SET name = ?, description = ?, profile = ?
                WHERE CID = ?
                """;
        try {
            ds.setAutoCommit(false);
            int changed;
            try (PreparedStatement ps = ds.prepareStatement(query)) {
                ps.setString(1, career.getCareerName());
                ps.setString(2, career.getCareerDescription());
                ps.setString(3, career.getCareerProf());
                ps.setInt(4, career.getCID());
                changed = ps.executeUpdate();
            }
            if (changed == 0) {
                ds.rollback();
                return false;
            }
            clearRequirements(career.getCID());
            saveRequirements(career.getCID(), career.getRequirements());
            ds.commit();
            return true;
        } catch (SQLException e) {
            rollbackQuietly();
            System.err.println("Failed to update Career Profile: " + e.getMessage());
            return false;
        } finally {
            restoreAutoCommit();
        }
    }

    @Override
    public boolean deleteCareerProfile(int CID) {
        // CareerRequiredSkills, CareerRequiredDegrees, StudentCareer and RecommendationHistory
        // all cascade from CareerProfiles, so one statement is enough.
        try (PreparedStatement ps = ds.prepareStatement("DELETE FROM CareerProfiles WHERE CID = ?")) {
            ps.setInt(1, CID);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Failed to delete Career Profile: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Career loadCareerProfile(int CID) {
        String query = "SELECT CID, name, description, profile FROM CareerProfiles WHERE CID = ?";
        try (PreparedStatement ps = ds.prepareStatement(query)) {
            ps.setInt(1, CID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buildCareer(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to load Career Profile: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Career> loadAllCareerProfiles() {
        List<Career> careers = new ArrayList<>();
        String query = "SELECT CID, name, description, profile FROM CareerProfiles ORDER BY name";
        try (PreparedStatement ps = ds.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                careers.add(buildCareer(rs));
            }
        } catch (SQLException e) {
            System.err.println("Failed to load Career Profiles: " + e.getMessage());
        }
        return careers;
    }

    @Override
    public List<Skill> loadAllSkills() {
        List<Skill> skills = new ArrayList<>();
        try (PreparedStatement ps = ds.prepareStatement("SELECT SkID, SkillName FROM Skills ORDER BY SkillName");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                skills.add(new Skill(rs.getInt("SkID"), rs.getString("SkillName")));
            }
        } catch (SQLException e) {
            System.err.println("Failed to load Skills: " + e.getMessage());
        }
        return skills;
    }

    Career buildCareer(ResultSet rs) throws SQLException {
        int CID = rs.getInt("CID");
        return new Career(CID, rs.getString("name"), rs.getString("description"),
                rs.getString("profile"), loadRequirements(CID));
    }

    Requirements loadRequirements(int CID) throws SQLException {
        HashSet<Skill> skills = new HashSet<>();
        String skillQuery = """
                SELECT s.SkID, s.SkillName
                FROM Skills s
                INNER JOIN CareerRequiredSkills crs ON s.SkID = crs.SkID
                WHERE crs.CID = ?
                """;
        try (PreparedStatement ps = ds.prepareStatement(skillQuery)) {
            ps.setInt(1, CID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    skills.add(new Skill(rs.getInt("SkID"), rs.getString("SkillName")));
                }
            }
        }
        HashSet<String> degrees = new HashSet<>();
        try (PreparedStatement ps = ds.prepareStatement(
                "SELECT DegreeName FROM CareerRequiredDegrees WHERE CID = ?")) {
            ps.setInt(1, CID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    degrees.add(rs.getString("DegreeName"));
                }
            }
        }
        return new Requirements(skills, degrees);
    }

    private void clearRequirements(int CID) throws SQLException {
        try (PreparedStatement ps = ds.prepareStatement("DELETE FROM CareerRequiredSkills WHERE CID = ?")) {
            ps.setInt(1, CID);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = ds.prepareStatement("DELETE FROM CareerRequiredDegrees WHERE CID = ?")) {
            ps.setInt(1, CID);
            ps.executeUpdate();
        }
    }
    private void saveRequirements(int CID, Requirements requirements) throws SQLException {
        if (requirements == null) {
            return;
        }
        try (PreparedStatement ps = ds.prepareStatement(
                "INSERT INTO CareerRequiredSkills (CID, SkID) VALUES (?, ?) ON CONFLICT DO NOTHING")) {
            for (Skill skill : requirements.getSkills()) {
                ps.setInt(1, CID);
                ps.setInt(2, skill.getSkillID());
                ps.addBatch();
            }
            ps.executeBatch();
        }
        try (PreparedStatement ps = ds.prepareStatement(
                "INSERT INTO CareerRequiredDegrees (CID, DegreeName) VALUES (?, ?) ON CONFLICT DO NOTHING")) {
            for (String degree : requirements.getDegrees()) {
                ps.setInt(1, CID);
                ps.setString(2, degree);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
    private void rollbackQuietly() {
        try {
            ds.rollback();
        } catch (SQLException ignored) {
            // nothing more can be done
        }
    }
    private void restoreAutoCommit() {
        try {
            ds.setAutoCommit(true);
        } catch (SQLException ignored) {
            // nothing more can be done
        }
    }
    private Student buildStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("SID"),
                rs.getString("name"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getDate("dob"),
                rs.getString("address"),
                rs.getString("gender"),
                rs.getString("role")
        );
    }
}
