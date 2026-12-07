import database.Database;

import java.util.*;

public class Main {
    private void browse(){}
    private void CareerTest(){}
    private void home(){}


    //method used to display the current career suitabilities for the student
    public static void DisplayCareerSuitability(Map<Career, Integer> scores){
        List<Map.Entry<Career, Integer>> entries = new ArrayList<>(scores.entrySet());
        entries.sort(Map.Entry.<Career, Integer>comparingByValue().reversed());

        for (Map.Entry<Career, Integer> entry : entries) {
            System.out.println(entry.getKey().getCareerName() + ": " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Kafca, your Ai assisted application designed to help students find their careers.");

        Database db = new Database();
       // db.Connect();
        // db.Disconnect();
        // helloooo



        //Test for creating a student and their respective student profile
        Student newStudent = new Student(1, "Fair","Vilpen","dude","12/05/2006","65 eliz",21);
        newStudent.CreateStudentProfile(Degree.ComputerScience,EnumSet.of(Skill.Coding, Skill.Teamwork) );
        newStudent.studentProfile.addSkill(Skill.ForeignLanguages);
        newStudent.DisplayStudent();
        newStudent.DisplayStudentProfile();

        //have added a CareerRegistry to add all the careers and store them, don't to add students to the registry, because only 1 student can use a single instance of this program at a time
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

        //test for student resource recommendation
        ResourceRegistry newResourceRegistry = new ResourceRegistry();
        Set<Skill> skills = EnumSet.of(Skill.Coding,Skill.Teamwork);
        DevelopmentResource newDevelopmentResource = new DevelopmentResource(1,"newResource","Description", ResourceType.BOOK, skills );
        newResourceRegistry.addResource(newDevelopmentResource);
        System.out.println(newResourceRegistry.findBySkills(newStudent.studentProfile.getSkills())); //returns a list of resources


        //test for the career advisor creating a development resource
        CareerAdvisor newAdvisor = new CareerAdvisor(1, "Kabanshi","Kafca", "password","Email");


        }



    }

