package Service;


import Database.CareerImplementation;
import Database.StudentImplementation;
import Session.CareerAdvisor;
import Session.Student;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class Verify_Register {
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,20}$");
    private static final Pattern Username_PATTERN = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z]).{6,20}$");

    private CareerImplementation CI = new CareerImplementation();
    private StudentImplementation SI = new StudentImplementation();

    public static final String USERNAME_RULE =
            "Username must be 6-20 characters with at least one upper-case and one lower-case letter.";
    public static final String PASSWORD_RULE =
            "Password must be 8-20 characters with at least one upper-case letter, one lower-case letter and one digit.";


    private String checkCredentials(String username, String password) {
        if (username == null || !Username_PATTERN.matcher(username).matches()) {
            return USERNAME_RULE;
        }
        if (password == null || !PASSWORD_PATTERN.matcher(password).matches()) {
            return PASSWORD_RULE;
        }
        if (SI.usernameExists(username)) {
            return "That username is already taken.";
        }
        return null;
    }

    //Career Advisor Registration
    public String registerAdvisor(String username, String password) {
        String problem = checkCredentials(username, password);
        if (problem != null) {
            return problem;
        }
        return CI.RegisterAdvisor(new CareerAdvisor(username, password))
                ? null : "The advisor could not be saved. Please try again.";
    }

    //After checks
    public String registerStudent(String fullname, String gender, LocalDate dob, String address,
                                  String username, String password) {
        if (fullname == null || fullname.isBlank()) {
            return "Please enter your first and last name.";
        }
        if (gender == null || gender.isBlank()) {
            return "Please choose a gender option.";
        }
        if (dob == null || !dob.isBefore(LocalDate.now())) {
            return "Date of birth must be in the past.";
        }
        String problem = checkCredentials(username, password);
        if (problem != null) {
            return problem;
        }
        Student student = new Student(fullname.trim(), gender, dob,
                address == null ? "" : address.trim(), username, password);
        return SI.RegisterStudent(student) ? null : "The student could not be saved. Please try again.";
    }

    //How to switch from Student to career Advisor

    public Verify_Register() {}
}
