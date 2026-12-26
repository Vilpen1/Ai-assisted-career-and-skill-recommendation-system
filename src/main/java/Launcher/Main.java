package Launcher;

import Database.Database;
import Visuals.AppInterFace;
import Session.Career;

import javafx.application.Application;
import java.io.IOException;
import java.sql.SQLException;
import java.util.EnumSet;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to Kafca, your Ai assisted application designed to help students find their careers.");

        Database db = new Database("kafka","kafka123");
        if(!db.isConnected()){
            System.err.println("Database Not Connected");
            return;
        }
        Application.launch(AppInterFace.class, args);
        try {
            db.Disconnect();
        } catch (NullPointerException e) {
            System.err.println("There was Nothing to Disconnect: "+e.getMessage());
        }
    }
    //Can't blame us for getting a CLI model to work first

    /*
    //Test for creating a student and their respective student profile
    StudentController newStudent = new StudentController(1, "Fair","Vilpen","dude","12/05/2006","65 eliz",21);
        newStudent.CreateStudentProfile(Degree.ComputerScience,EnumSet.of(Skill.Coding, Skill.Teamwork) );
        newStudent.studentProfile.addSkill(Skill.ForeignLanguages);
        newStudent.DisplayStudent();
        newStudent.DisplayStudentProfile();

    //have added a src.main.java.Sessions.CareerRegistry to add all the careers and store them, don't to add students to the registry, because only 1 student can use a single instance of this program at a time
    CareerRegistry registry = new CareerRegistry(); //registry should only be accessed by the Career advisor

    //Test for creating a new Career and its requirements
    Requirements tempReq = new Requirements(EnumSet.of(Skill.Coding,Skill.Teamwork),Degree.ComputerScience);
    Career newCareer = new Career(1,"Lead Developer","Coding job", "Coding",tempReq);
        registry.addCareer(newCareer);
        newCareer.DisplayCareer();
        newCareer.DisplayCareerRequirements();

    //Test for generating another Career through the registry
    Requirements tempReq2 = new Requirements(EnumSet.of(Skill.Communication,Skill.Teamwork),Degree.BioMed);
    Career nurse = new Career(2,"Nursing","Looking after patients", "Medicine",tempReq2);
        registry.addCareer(nurse);

    //Test to generate a suitability score for the student, compared to the careers in the registry
    Map<Career, Integer> scores = registry.calculateScores(newStudent);
    DisplayCareerSuitability(scores);//displays career suitabilities


    //Test for the skill miss and match
        System.out.println(newStudent.studentProfile.SkillMatch(newCareer.getRequirements()));
        System.out.println(newStudent.studentProfile.SkillMissing(newCareer.getRequirements()));

    //Test for student shortlist
        newStudent.studentProfile.addToShortlist(1);
        newStudent.studentProfile.addToShortlist(2);

    //display the student shortlist alongside their calculated suitability score
    Map<Career, Integer> shortlist = registry.scoreShortlist(newStudent);
        shortlist.forEach((career, score) ->
            System.out.println(career.getCareerName() + ": " + score + " points"));
*/

}

