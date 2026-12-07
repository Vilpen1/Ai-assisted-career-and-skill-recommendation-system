import Sessions.Users;
import java.util.Collections;
import java.time.LocalDate;
import java.util.EnumSet;
import java.util.Set;

public class Student extends Users {
    private int id;
    private String fullName;
    private String userName;
    private String password;
    private String dateOfBirth;
    private String address;
    private int age;
    public CareerProfile studentProfile; //this holds the students skills and degrees

    private static final int POINTS_PER_SKILL = 10; //used in calculating the suitability score

    private String careerPreferences;
    private int careerSuitabilityScore;

    //Student creates their own career profile; adds their Degrees, skills and any preferences
    public void CreateStudentProfile(Degree degree, Set<Skill> skills) {
        this.studentProfile = new CareerProfile(degree, skills);
    }

    
    //constructor
    public Student(int id, String fullName, String userName, String password,String dateOfBirth, String address, int age){
        super(userName, password ); //matches the username/password from the User class to the Student class
        this.id = id;
        this.fullName = fullName;
        this.userName = userName;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.age = age;
        //an empty student profile should automatically be made upon creation of a new student

    }

    //display the student that was made in Main
    public void DisplayStudent(){
        System.out.println("Student ID: " + id);
        System.out.println("Full Name: " + fullName);
        System.out.println("Username: " + userName);
        System.out.println("Password: " + password);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Address: " + address);
        System.out.println("Age: " + age);

    }

    public void DisplayStudentProfile(){

        System.out.println(studentProfile.getDegree());
        System.out.println(studentProfile.getSkills());
    }

    //used to generate a suitability score for the student, this gets stored later, will be tied to the selected career
    public int SuitabilityScoreCalculator(Requirements careerRequirements) {
        int score = 0;
        int max_score = 100;
        boolean degreeOk = studentProfile.getDegree().compareTo(careerRequirements.requiredDegree()) >= 0;

        for (Skill skill : careerRequirements.skills()) { //loops over every skill in the requirements, if the student matches it their score is increased //maximum score will be 100
            if (studentProfile.hasSkill(skill)) {
                score += POINTS_PER_SKILL;
            }
        }

        if (degreeOk)score +=50;
        if (score > max_score) {score = max_score;}//doesnt allow score to go over 100
        careerSuitabilityScore = score;
        return score;
    }




    public void DisplaySuitabilityScore() {
        System.out.println(careerSuitabilityScore);
    }


}
