package Database;

import DataAccessObjects.StudentDAO;
import Session.*;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

/* Description
 *
 * Method Logistics
 *
 * certain actions from HomeScreen have a tailor made Database Query
 *
 * General user actions are designed to arrive as a string then processed by templates
 *
 * Class does not need current session information just accessed and used
 * updateSkillGeneralQuery uses Hashset -> List -> Hashset
 * updateQuery uses Postgresql native ArrayType
 * Imagine Refactoring the entire database package to function on SQlite...I have a tought day ahead*/

public class StudentImplementation implements StudentDAO {
    private final Connection ds = Database.getConnection();
    private final CareerImplementation CI = new CareerImplementation();
    //According to original Schema this is not meant to be here but simplified my workload

    /*Authentication and Reg*/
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
    public Student findStudent(String username, String password){
        String query = """
                SELECT SID,name,gender,dob,address,username,password,role 
                FROM Students WHERE username = ? AND password = ?
                """;

        try (PreparedStatement ps = ds.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, password);   // should not exist
            // for simplicity and scale of this project the password is checked directly

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buildStudent(rs); // Weak Point as Password is checked Directly
                }
            }
        } catch (SQLException e) {
            System.err.println("Error trying to Login Student: "+e.getMessage());
        }
        return null;
    } //can be made with Optional<User> that eradicates the juggling of User.class Object

    @Override
    public boolean RegisterStudent(Student student){
        String query = """
                INSERT INTO Students
                (name, gender, dob, address, username, password)
                VALUES (?, ?, ?, ?, ?, ?)
                """ ;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setString(1, student.getFullName());
            ps.setString(2, student.getGender());
            ps.setDate(3, student.getDoB());
            ps.setString(4, student.getAddress());
            ps.setString(5, student.getUserName());
            ps.setString(6, student.getPassword());
            ps.executeUpdate();
            return true;
        } catch (SQLException e){
            System.err.println("Failed to register student: " + e.getMessage());
            return false;
        }
    }
    //to avoid SQL in a none database package class, RegisterStudent is made this way

    public boolean usernameExists(String username){
        String query = """
                SELECT 1 FROM Students WHERE username = ?
                UNION ALL
                SELECT 1 FROM CareerAdvisors WHERE username = ?
                """;
        try (PreparedStatement ps = ds.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error checking username: " + e.getMessage());
            return true; // fail closed: do not allow a registration we could not check
        }
    }



    /*Tracking Recommendation*/


    @Override
    public void saveRecommendation(int SID, int CID, int score, int matched, int missing){
        String query = """
                INSERT INTO RecommendationHistory(SID,CID,SuitabilityScore,SkillsMatched,SkillsMissing)
                VALUES (?, ?, ?, ?, ?)
        """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setInt(1, SID);
            ps.setInt(2, CID);
            ps.setInt(3, score);
            ps.setInt(4, matched);
            ps.setInt(5, missing);
            ps.executeUpdate();
        } catch (SQLException e){
            System.err.println("Failed to save recommendation: " + e.getMessage());
        }
    }
    public List<RecommendHistory> loadHistory(int SID){
        List<RecommendHistory> recommendations = new ArrayList<>();
        String query = """
                 SELECT rh.RecommendationID, rh.CID, rh.SuitabilityScore, rh.SkillsMatched,
                        rh.SkillsMissing, rh.DateGenerated,
                        cp.name, cp.description, cp.profile
                 FROM RecommendationHistory rh
                 INNER JOIN CareerProfiles cp ON cp.CID = rh.CID
                 WHERE rh.SID = ?
                 ORDER BY rh.DateGenerated DESC, rh.RecommendationID DESC
        """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setInt(1, SID);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Career career = new Career(rs.getInt("CID"), rs.getString("name"),
                            rs.getString("description"), rs.getString("profile"), new Requirements());
                    Timestamp when = rs.getTimestamp("DateGenerated");
                    LocalDateTime generated = when == null ? null : when.toLocalDateTime();
                    recommendations.add(new RecommendHistory(rs.getInt("RecommendationID"), SID, career,
                            rs.getInt("SuitabilityScore"), rs.getInt("SkillsMatched"),
                            rs.getInt("SkillsMissing"), generated));
                }
            }
        } catch(SQLException e){
            System.err.println("Recommendation History Error: " + e.getMessage());
        }
        return recommendations;
    }

    /* Careers */
    public List<Career> loadAllCareers(){
        return CI.loadAllCareerProfiles();
    }

    /*Shortlist*/

    public List<Career> loadShortList(int SID){
        List<Career> list = new ArrayList<>();
        String query = """
                SELECT cp.CID, cp.name, cp.description, cp.profile
                FROM CareerProfiles cp
                INNER JOIN StudentCareer sc ON cp.CID = sc.CID
                WHERE sc.SID = ?
                ORDER BY sc.DateAdded
                """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setInt(1, SID);
            try(ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    list.add(CI.buildCareer(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to load shortlist: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void addShortListCareer(int SID, int CID){
        String query = """
                INSERT INTO StudentCareer (SID, CID) VALUES (?, ?)
                ON CONFLICT (SID, CID) DO NOTHING
                """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setInt(1, SID);
            ps.setInt(2, CID);
            ps.executeUpdate();
        } catch (SQLException e){
            System.err.println("Failed to add to shortlist: " + e.getMessage());
        }
    }

    @Override
    public void removeCareer(int SID, int CID){
        try(PreparedStatement ps = ds.prepareStatement("DELETE FROM StudentCareer WHERE SID = ? AND CID = ?")){
            ps.setInt(1, SID);
            ps.setInt(2, CID);
            ps.executeUpdate();
        } catch (SQLException e){
            System.err.println("Failed to remove from shortlist: " + e.getMessage());
        }
    }


    public List<Skill> loadAllSkills(){
        return CI.loadAllSkills();
    }

    public List<SkillProgress> loadSkills(int SID){
        List<SkillProgress> outset = new ArrayList<>();

        String sql = """
                SELECT s.SkID, s.SkillName, ss.CurrentLevel, ss.TargetLevel, ss.LastUpdated
                FROM StudentSkills ss
                INNER JOIN Skills s ON s.SkID = ss.SkID
                WHERE ss.SID = ?
                ORDER BY s.SkillName
                """;
        try (PreparedStatement stmt = ds.prepareStatement(sql)) {
            stmt.setInt(1, SID);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Skill skill = new Skill(rs.getInt("SkID"), rs.getString("SkillName"));
                    Timestamp stamp = rs.getTimestamp("LastUpdated");
                    outset.add(new SkillProgress(
                            skill,
                            rs.getInt("CurrentLevel"),
                            rs.getInt("TargetLevel"),
                            stamp == null ? null : stamp.toLocalDateTime())
                    );
                }
            }
        } catch (SQLException e ){
            System.err.println("Error when Retrieving Skills: "+e.getMessage());
        }
        return outset;
    } //Aids the major LoadShort list
    //sql.Array -> Hashset -> Class instance is builky for one already bulky class.
    //Go modular and split the approach.

    public void addSkill(int SID, Skill skill, int current, int target){
        String query = """
                INSERT INTO StudentSkills( SID, SkID, CurrentLevel , TargetLevel)
                VALUES (?, ?, ?, ?)
                ON CONFLICT (SID, SkID) DO UPDATE
                SET CurrentLevel = EXCLUDED.CurrentLevel,
                    TargetLevel = EXCLUDED.TargetLevel,
                    LastUpdated = CURRENT_TIMESTAMP
        """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setInt(1, SID);
            ps.setInt(2, skill.getSkillID());
            ps.setInt(3, current);
            ps.setInt(4, target);
            ps.executeUpdate();
        }catch (SQLException e){
            System.err.println("Error when adding Skill: "+e.getMessage());
        }
    }
    public void updateSkillLevel(int SID, Skill skill, int level){
        String query = """
                UPDATE StudentSkills
                SET CurrentLevel = ?, LastUpdated = CURRENT_TIMESTAMP
                WHERE SID = ? AND SkID = ?
                """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setInt(1,level);
            ps.setInt(2, SID);
            ps.setInt(3,skill.getSkillID());
            ps.executeUpdate();
        } catch (SQLException e){
            System.err.println("Error when updating Skills: "+e.getMessage());
        }
    }
    public void deleteSkill(int SID, Skill skill){
        String query = """
                DELETE FROM StudentSkills
                WHERE SID = ? AND SkID = ?
                """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setInt(1,SID);
            ps.setInt(2,skill.getSkillID());
            ps.executeUpdate();
        } catch (SQLException e){
            System.err.println("Error when Deleting Skills: "+e.getMessage());
        }
    }
    public Skill findSkillByName(String skillName){
        String query = """
        SELECT SkID,
               SkillName
        FROM Skills
        WHERE SkillName = ?
        """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setString(1,skillName);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return new Skill(rs.getInt("SkID"), rs.getString("SkillName"));
                }
            }
        } catch (SQLException e){
            System.err.println("Error when Finding Skill: "+e.getMessage());
        }
        return null;
    }
    public void random(int SID, HashSet<String> skills){
        //Postgresql Specific Storage and Retrieval of skills
        //Store is done using PostgreSQL's native Text[]
        List<String> list = new ArrayList<>(skills);

        try{
            String sql = """
                    INSERT INTO StudentSkills (SID, SkillList) VALUES (?, ?::text[])
                    ON CONFLICT (SID)
                    DO UPDATE SET
                        SkillList = EXCLUDED.SkillList
                        """;
            try (PreparedStatement stmt = ds.prepareStatement(sql)) {
                stmt.setInt(1, SID);
                String arrayString = "{" + String.join(",", list) + "}";
                stmt.setString(2, arrayString);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            System.err.println("Error when Storing Skills: "+e.getMessage());
        }
    }
    //Update Target Level Is Unnecessary as you do it once and Forget


    /*Degrees*/
    //Degrees are not skills
    //You can add them but can't suddenly lose the Qualification
    public List<String> loadDegrees(int SID){
        List<String> output = new ArrayList<>();
        String sql = "SELECT DegreeName FROM StudentDegrees WHERE SID = ? ORDER BY DegreeName";
        try (PreparedStatement ps = ds.prepareStatement(sql)) {
            ps.setInt(1, SID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    output.add(rs.getString("DegreeName"));
                }
            }
        } catch (SQLException e ){
            System.err.println("Error when Retrieving Degrees: "+e.getMessage());
        }
        return output;
    }
    public void addDegree(int SID, String degree){
        String query = """
        INSERT INTO StudentDegrees
        (SID, DegreeName)
        VALUES (?, ?)
        ON CONFLICT (SID, DegreeName) DO NOTHING
        """;
        try(PreparedStatement ps = ds.prepareStatement(query)){
            ps.setInt(1, SID);
            ps.setString(2, degree);
            ps.executeUpdate();
        } catch(SQLException e){
            System.err.println("Degree Insert Error: " + e.getMessage());
        }
    }
    private HashSet<String> loadRequiredDegrees(int CID) throws SQLException {
        HashSet<String> degrees = new HashSet<>();
        String query = """
        SELECT DegreeName
        FROM CareerRequiredDegrees
        WHERE CID = ?
        """;
        try (PreparedStatement ps = ds.prepareStatement(query)) {
            ps.setInt(1, CID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    degrees.add(rs.getString("DegreeName"));
                }
            }
        }
        return degrees;
    }

    public void saveDegrees(int SID, List<String> degrees){
        //Postgresql Specific Storage and Retrieval of skills
        // Store using PostgreSQL's native array support
        List<String> list = new ArrayList<>(degrees);

        try{
            String sql = """
                    INSERT INTO StudentDegrees (SID, DegreeList) VALUES (?, ?::text[])
                    ON CONFLICT (SID)
                    DO UPDATE SET
                        DegreeList = EXCLUDED.DegreeList
                        """;
            try (PreparedStatement stmt = ds.prepareStatement(sql)) {
                stmt.setInt(1, SID);
                String array = "{" + String.join(",", list) + "}";
                stmt.setString(2, array);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            System.err.println("Error when Storing Skills: "+e.getMessage());
        }
    }
    //Set with a flag system in Verification. There is a catch for that thrown Exception

    public void updateSkillGeneralQuery(String query, Set<String> uniqueValues) {
        // Store: HashSet → List → Text[]
        //This is a template for other SQL database query use

        List<String> values = new ArrayList<>(uniqueValues);

        try{
            query = """
                    INSERT INTO StudentDegrees (SID, DegreeList) VALUES (?, ?)
                    DO UPDATE SET
                        DegreeList = EXCLUDED.DegreeList
                    """; // if

            try (PreparedStatement stmt = ds.prepareStatement(query)) {
                stmt.setInt(1, 808);
                for (String value : values) {
                    stmt.setInt(2, values.indexOf(value));
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        } catch (SQLException e ){
            System.err.println("Error when Retrieving Skills: "+e.getMessage());
        }

        //Text[] → List → HashSet
        List<String> retrieved = new ArrayList<>();
        String selectSql = "SELECT SkillList FROM StudentSkills WHERE SID = ?";

        try {
            try (PreparedStatement stmt = ds.prepareStatement(selectSql)) {
                stmt.setInt(1, 808);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        retrieved.add(rs.getString("SkillList"));
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error when Retrieving Skills: "+e.getMessage());
        }

        Set<String> outset = new HashSet<>(retrieved);
    }
    //Contains a generalised Convert/Retrieve System for cross Database use
}
