package Database;

import java.sql.*;
/// I made this to test the connection on my laptop which is failing
/// try yours and see if it works
//"jdbc:sqlite:careers.db"; remember to change this for future use but here for credit

public class Database {
    private static String dbURL = "jdbc:postgresql://localhost:5432/postgres";
    private static String username;
    private static String password;
    private static Connection db;


    public Database(String username, String password) {
        this.username = username;
        this.password = password;
        Connect(); //Private Method
        if(db!=null){
            InitialiseDB();
        }
    }

    private void Connect() {
        try {
            db = DriverManager.getConnection(dbURL, username, password);
            System.out.println("Connected to database successfully");
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check output console");
        }
    }

    public static Connection getConnection() {
        return db;
    } //actual connection details are encapsulated
    // weak point as everything is routed through this one connection

    public void Disconnect() throws NullPointerException {
        try {
            db.close();
            System.out.println("database.Database successfully closed");
        } catch (SQLException e) {
            System.out.println("Failed to close database connection");
        }
    }

    public boolean isConnected() {
        return db != null;
    }

    //Approval not needed 10/12/2026.
    private void InitialiseDB(){
        String studentTable = """
            CREATE TABLE IF NOT EXISTS Students (
                SID SERIAL PRIMARY KEY,
                name VARCHAR(100) NOT NULL,
                gender VARCHAR(10),
                dob DATE,
                address TEXT,
                username VARCHAR(50) UNIQUE NOT NULL,
                password VARCHAR(255) NOT NULL,
                role VARCHAR(20) DEFAULT 'Student',
                approved BOOLEAN DEFAULT TRUE
            );
        """;

        String careerAdvisorsTable = """
            CREATE TABLE IF NOT EXISTS CareerAdvisors (
                AID SERIAL PRIMARY KEY,
                username VARCHAR(50) UNIQUE NOT NULL,
                password VARCHAR(255) NOT NULL,
                role VARCHAR(20) DEFAULT 'Advisor',
                approved BOOLEAN DEFAULT TRUE
            );
            """; //User Profiles of a Career Advisor
        String skillsTable = """
            CREATE TABLE IF NOT EXISTS Skills (
                SkID SERIAL PRIMARY KEY,
                SkillName VARCHAR(100) UNIQUE NOT NULL
            );
        """;
        String studentSkillsTable = """
            CREATE TABLE IF NOT EXISTS StudentSkills (
                SID INT NOT NULL,
                SkID INT NOT NULL,
                CurrentLevel INT DEFAULT 0,
                TargetLevel INT DEFAULT 0,
                LastUpdated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                PRIMARY KEY (SID, SkID),
            
                FOREIGN KEY (SID)
                    REFERENCES Students(SID)
                    ON DELETE CASCADE,
                FOREIGN KEY (SkID)
                    REFERENCES Skills(SkID)
                    ON DELETE CASCADE
            );
            """; //Used by Student has these skills

        String studentDegreesTable = """
            CREATE TABLE IF NOT EXISTS StudentDegrees (
                SID INT NOT NULL,
                DegreeName VARCHAR(100) NOT NULL,
                PRIMARY KEY (SID, DegreeName),
            
                FOREIGN KEY (SID)
                    REFERENCES Students(SID)
                    ON DELETE CASCADE
            );
            """; //Used by Student has these Degrees
        String careerProfilesTable = """
            CREATE TABLE IF NOT EXISTS CareerProfiles (
                CID SERIAL PRIMARY KEY,
                name VARCHAR(100) NOT NULL,
                description TEXT NOT NULL,
                profile VARCHAR(100) NOT NULL
            );
            """; //The Description of a career not an advisor
        String careerRequiredSkillsTable = """
            CREATE TABLE IF NOT EXISTS CareerRequiredSkills (
                CID INT NOT NULL,
                SkID INT NOT NULL,
            
                PRIMARY KEY (CID, SkID),
            
                FOREIGN KEY (CID)
                    REFERENCES CareerProfiles(CID)
                    ON DELETE CASCADE,
            
                FOREIGN KEY (SkID)
                    REFERENCES Skills(SkID)
                    ON DELETE CASCADE
            );
            """;

        String careerRequiredDegreesTable = """
            CREATE TABLE IF NOT EXISTS CareerRequiredDegrees (
                CID INT NOT NULL,
                DegreeName VARCHAR(100) NOT NULL,
            
                PRIMARY KEY (CID, DegreeName),
            
                FOREIGN KEY (CID)
                    REFERENCES CareerProfiles(CID)
                    ON DELETE CASCADE
            );
            """;

        String studentCareerTable = """
            CREATE TABLE IF NOT EXISTS StudentCareer (
                SID INT NOT NULL,
                CID INT NOT NULL,
                DateAdded TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            
                PRIMARY KEY (SID, CID),
            
                FOREIGN KEY (SID)
                    REFERENCES Students(SID)
                    ON DELETE CASCADE,
            
                FOREIGN KEY (CID)
                    REFERENCES CareerProfiles(CID)
                    ON DELETE CASCADE
            );
            """;
        String recommendationHistoryTable = """
            CREATE TABLE IF NOT EXISTS RecommendationHistory (
                RecommendationID SERIAL PRIMARY KEY,
                SID INT NOT NULL,
                CID INT NOT NULL,
                SuitabilityScore INT,
                SkillsMatched INT,
                SkillsMissing INT,
                DateGenerated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            
                FOREIGN KEY (SID)
                    REFERENCES Students(SID)
                    ON DELETE CASCADE,
            
                FOREIGN KEY (CID)
                    REFERENCES CareerProfiles(CID)
                    ON DELETE CASCADE
            );
            """;


        /*Seed Data*/


        String studentSeed = """
            INSERT INTO Students
            (name, gender, dob, address, username, password)
            VALUES
            ('Fair Vilpen',
                'Male',
                DATE '2006-07-12',
                '65 Eliz Way',
                'kafca',
                'kafca12')
            ON CONFLICT (username) DO NOTHING;
            """;

        String skillSeed = """
            INSERT INTO Skills (SkillName)
            VALUES
            ('Science'),('SQL'),
            ('JavaFX'),('Punctual'),
            ('Project Management')
            ON CONFLICT (SkillName) DO NOTHING;
            """;
        String advisorSeed = """
            INSERT INTO CareerAdvisors (username, password)
            VALUES ('AdvisorOne', 'Advisor123')
            ON CONFLICT (username) DO NOTHING;
            """;
        try{
            //System.out.println("Dummy in place");
            PreparedStatement ps = db.prepareStatement(studentTable);
            ps.executeUpdate();
            ps = db.prepareStatement(careerAdvisorsTable);
            ps.executeUpdate();
            ps = db.prepareStatement(skillsTable);
            ps.executeUpdate();
            ps = db.prepareStatement(studentSkillsTable);
            ps.executeUpdate();
            ps = db.prepareStatement(studentDegreesTable);
            ps.executeUpdate();
            ps = db.prepareStatement(careerProfilesTable);
            ps.executeUpdate();
            ps = db.prepareStatement(careerRequiredSkillsTable);
            ps.executeUpdate();
            ps = db.prepareStatement(careerRequiredDegreesTable);
            ps.executeUpdate();
            ps = db.prepareStatement(studentCareerTable);
            ps.executeUpdate();
            ps = db.prepareStatement(recommendationHistoryTable);
            ps.executeUpdate();
            ps = db.prepareStatement(studentSeed);
            ps.executeUpdate();
            ps = db.prepareStatement(skillSeed);
            ps.executeUpdate();
            ps =  db.prepareStatement(advisorSeed);
            ps.executeUpdate();
            seedCareers();
            //System.out.println("Dummy has seen end");
            System.out.println("Database successfully created!");
        } catch (SQLException e) {
            System.err.println("Student Table was never Created!"+e.getMessage());
        }
    }

    private void seedCareers() throws SQLException {
        try (Statement st = db.createStatement(); // weak point the [Statement] is site for SQL injection
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM CareerProfiles")) {
            rs.next();
            if (rs.getInt(1) > 0) {
                return;
            }
        }
        seedCareer("Data Analyst", "Turns raw data into reports that support decisions.",
                "Data and Statistics", new String[]{"SQL", "Science"}, new String[]{"Mathematics"});
        seedCareer("Software Developer", "Designs, builds and tests software.",
                "Computer Science", new String[]{"SQL", "JavaFX", "Project Management"},
                new String[]{"ComputerScience"});
        seedCareer("Project Manager", "Plans work, manages teams and delivers projects on time.",
                "Management", new String[]{"Project Management", "Punctual"}, new String[]{});
        seedCareer("Research Scientist", "Carries out experiments and publishes findings.",
                "Science", new String[]{"Science", "Punctual"}, new String[]{"BioMed"});
    }

    private void seedCareer(String name, String description, String profile,
                            String[] skills, String[] degrees) throws SQLException {
        int CID;
        try (PreparedStatement ps = db.prepareStatement(
                "INSERT INTO CareerProfiles (name, description, profile) VALUES (?, ?, ?) RETURNING CID")) {
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setString(3, profile);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                CID = rs.getInt(1);
            }
        }
        for (String skill : skills) {
            try (PreparedStatement ps = db.prepareStatement(
                    "INSERT INTO CareerRequiredSkills (CID, SkID) SELECT ?, SkID FROM Skills WHERE SkillName = " +
                            "? ON CONFLICT DO NOTHING")) {
                ps.setInt(1, CID);
                ps.setString(2, skill);
                ps.executeUpdate();
            }
        }
        for (String degree : degrees) {
            try (PreparedStatement ps = db.prepareStatement(
                    "INSERT INTO CareerRequiredDegrees (CID, DegreeName) VALUES (?, ?) ON CONFLICT DO NOTHING")) {
                ps.setInt(1, CID);
                ps.setString(2, degree);
                ps.executeUpdate();
            }
        }
    }

}