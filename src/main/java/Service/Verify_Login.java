package Service;

import Database.CareerImplementation;
import Database.StudentImplementation;
import Session.CareerAdvisor;
import Session.Student;
import Session.StudentUser;

/*
* Description
*
* The intention is the Login Method containing SQL is never directly
* Verifies a login Attempt */

public class Verify_Login {
    private StudentImplementation UI = new StudentImplementation();
    private CareerImplementation CI = new CareerImplementation();
    private StudentUser studentUser;
    private CareerAdvisor careerAdvisor;


    //Visuals to Service Rule
    //Rule: Only <service> Package has <database> package access. I lied Session needed that

    /*Getters*/
    public StudentUser getStudentUser() {return studentUser;}
    public CareerAdvisor getCareerAdvisor() {return careerAdvisor;}


    public boolean Login(String username, String password) {

        Student student = UI.findStudent(username, password); //null for Career Advisor
        if (student != null) {
            studentUser = new StudentUser(student);
            return true;
        }

        careerAdvisor = CI.findCareerAdvisor(username, password);
        return careerAdvisor != null;

    }

    public boolean isStudent(){return studentUser != null;}
    public boolean isAdvisor(){return careerAdvisor != null;}


    public Verify_Login(){}

}
//Maps the students career shortlist with a calculated suitability score
//    public Map<Career, Integer> scoreShortlist(Student student) {
//        Map<Career, Integer> scores = new LinkedHashMap<>();
//
//        for (int id : student.studentProfile.getShortlistIds()) {
//            Career career = careers.get(id);
//            if (career != null) {                  // skip careers the admin has deleted
//                scores.put(career, student.SuitabilityScoreCalculator(career.getRequirements()));
//            }
//        }
//        return scores;
//    } ask fair so that we can implement it together