package Session;

import Database.CareerImplementation;

import java.util.Set;

public class Career {
    private  int CID;
    private  String careerName;
    private  String careerDescription;
    private  String careerProf; // Quick Field of Study Description
    private  Requirements careerRequirements; // a list of required skills and required degrees, will be used to produce a suitability score for the student

    public int getCID() {
        return CID;
    }
    public String getCareerName(){return careerName;}
    public String getCareerDescription(){return careerDescription;}
    public String getCareerProf(){return careerProf;}
    public Requirements getRequirements() {
        return careerRequirements;
    }
    public Set<Skill> getSkills() {
        return careerRequirements.getSkills();
    }

    /* Profile Editorial Controls */
    public boolean save(){
        CareerImplementation CI = new CareerImplementation();
        if (CID == 0) {
            int newCID = CI.createCareerProfile(this);
            if (newCID < 0) {
                return false;
            }
            this.CID = newCID;
            return true;
        }
        return CI.updateCareerProfile(this);
    }

    public void updateDescription(String description){
        this.careerDescription = description;
    }

    public void updateRequirements(Requirements requirements){
        this.careerRequirements = requirements;
    }

    //Means the Field of study description
    public void updateCareerProfile(String newCompleteProfile){
        this.careerProf = newCompleteProfile;
    }

    public boolean deleteCareerProfile(){
        return new CareerImplementation().deleteCareerProfile(this.CID);
    }

    @Override
    public String toString() {
        return careerName;
    }

    //Constructor
    public Career(String careerName, String careerDescription, String careerProf, Requirements careerRequirements) {
        this.careerName = careerName;
        this.careerDescription = careerDescription;
        this.careerProf = careerProf;
        this.careerRequirements = careerRequirements;
        CID = 0;// 0 means "not saved yet"; save() fills it in
    }

    public Career(int CID, String careerName, String careerDescription, String careerProf,Requirements careerRequirements) {
        this.CID = CID;
        this.careerName = careerName;
        this.careerDescription = careerDescription;
        this.careerProf = careerProf;
        this.careerRequirements = careerRequirements == null ? new Requirements() : careerRequirements;
    }
}
