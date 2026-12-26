package Service;

import Database.CareerImplementation;
import Database.StudentImplementation;
import Session.Career;
import Session.Skill;
import Session.Student;

import java.util.List;

/*
 * Lets the screens read careers, skills and students without touching the database package.
 */
public class CareerCatalogService {
    private final CareerImplementation CI = new CareerImplementation();

    public List<Career> allCareers() {
        return CI.loadAllCareerProfiles();
    }

    public List<Skill> allSkills() {
        return CI.loadAllSkills();
    }

    public List<Student> allStudents() {
        return CI.loadAllStudents();
    }
}