package Sessions;

import java.util.*;
import database.*;

public class Career {
    private int id;
    private String careerName;
    private String careerDescription;
    private String careerProf; //for example a career in a hospital, would have a degree/ suitability towards a medicine degree
    private int suitabilityScore;
    private  final Requirements careerRequirements; // a list of required skills and required degrees, will be used to produce a suitability score for the student

    //Constructor
    public Career(int id, String careerName, String careerDescription, String careerProf, Requirements careerRequirements) {
        this.id = id;
        this.careerName = careerName;
        this.careerDescription = careerDescription;
        this.careerProf = careerProf;

        this.careerRequirements = careerRequirements;
    }

    public int getId() {
        return id;
    }

    public String getCareerName(){return careerName;}

    public void DisplayCareer(){
        System.out.println(careerName);
        System.out.println(careerDescription);
    }


    public void DisplayCareerRequirements() {
        System.out.println(careerRequirements.skills());
        System.out.println(careerRequirements.requiredDegree());
    }



    public Requirements getRequirements() {
        return careerRequirements;
    }

    public Set<Skill> getSkills() {
        return careerRequirements.skills();
    }


}
