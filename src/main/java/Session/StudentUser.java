package Session;

import Database.StudentImplementation;
import Service.CareerUtilityService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Comparator;
import java.util.List;
/*
 * Description
 *
 * Session.StudentUser is a level system Class.
 *
 * Student User is a result of a Student existing.
 * You cannot be a user without first existing
 *
 * Using Password-Username pairs to query a db for a matching pair
 *
 * 404 errors asks the user to create a profile
 * */


public class StudentUser {
    private Student profile;
    private StudentImplementation SI = new StudentImplementation();
    // Allows StudentUser.class to make Queries

    private final ObservableList<SkillProgress> skills = FXCollections.observableArrayList();
    private final ObservableList<CareerCompare> careerComparisons = FXCollections.observableArrayList();
    private final ObservableList<RecommendHistory> recommendHistory = FXCollections.observableArrayList();
    private final ObservableList<Career> ShortList = FXCollections.observableArrayList();
    private final ObservableList<String> degrees = FXCollections.observableArrayList();

    /*Getters*/

    public Student getProfile() {return profile;} //instance sharing
    public int getSID() {return profile.getSID();}
    public String getUserName() {return profile.getUserName();}
    public ObservableList<CareerCompare> getCareerComparisons(){return careerComparisons;}
    public ObservableList<RecommendHistory>getRecommendHistory(){return recommendHistory;}
    public ObservableList<SkillProgress> getSkills(){return skills;}
    public ObservableList<Career> getShortList(){return ShortList;}

    //initialse
    private void FindAttributeofSession() {

        loadskills();
        loadRecommendHistory();
        loadShortList();
        loadDegree();
    }

    /*Student Skills...Manipulate ShortList*/
    //update StudentImp
    public void loadskills() {
        skills.setAll(SI.loadSkills(profile.getSID()));
    }
    //change table design for StudentSkills
    public void updateSkillLvL(Skill skill, int newLevel){
        SI.updateSkillLevel(profile.getSID(), skill, newLevel);
        loadskills();
    }

    public void addSkill(Skill skill, int current, int target){
        SI.addSkill( profile.getSID(),skill, current, target);
        loadskills();
    }

    public boolean addSkillGUI(String skillName, int current, int target){
        Skill skill = SI.findSkillByName(skillName);
        if(skill == null){
            return false;
        }
        addSkill(skill, current, target);
        return true;
    }

    public List<Skill> getAvailableSkills(){
        return SI.loadAllSkills();
    }

    public List<Career> getAvailableCareers(){
        return SI.loadAllCareers();
    }


    public void deleteSkill(Skill skill){
        SI.deleteSkill(profile.getSID(), skill);
        loadskills();
    }

    /*Recommendation History*/

    //UpdateUI
    public void loadRecommendHistory(){recommendHistory.setAll(SI.loadHistory(profile.getSID()));}

    public void saveRecommendation(Career career, int Suitscore, int matched, int missing){
        SI.saveRecommendation(profile.getSID(),career.getCID(),Suitscore,matched,missing);
    }

    public void compareCareers(List<Career> careers){
        careerComparisons.clear();
        for(Career career : careers){
            int score = CareerUtilityService.calcSuitScore(skills, career.getRequirements());
            List<String> gaps = CareerUtilityService.calulateGaps(skills, career.getRequirements());
            careerComparisons.add(new CareerCompare(career,score, gaps));
        }

        careerComparisons.sort(Comparator.comparingInt(CareerCompare :: getSuitScore).reversed());
    }

    public void loadShortList(){
        ShortList.setAll(SI.loadShortList(profile.getSID()));
    }
    public void saveToShortList(Career career){
        SI.addShortListCareer(profile.getSID(),career.getCID());
        loadShortList();
    }
    public void removeFromShortList(Career career){
        SI.removeCareer(profile.getSID(),career.getCID());
        loadShortList();
    }

    public void generateRecommendHistory(){
        compareCareers(getAvailableCareers());
        for(CareerCompare result : careerComparisons){
            saveRecommendation(result.getCareer(),result.getSuitScore(),
                    result.getMatchedCount(), result.getGapCount());
        }
        loadRecommendHistory();
    }

    public Career findCareer(int CID){
        for(Career career:ShortList){
            if(career.getCID() == CID){
                return career;
            }
        }
        return null;
    }

    public void addDegree(String degree){
        SI.addDegree(profile.getSID(),degree);
        degrees.setAll(SI.loadDegrees(profile.getSID()));
    }

    public List<String> loadDegree(){
        degrees.setAll(SI.loadDegrees(profile.getSID()));
        return degrees;
    }
    public ObservableList<String> getDegrees(){return degrees;}

   // public ObservableList<String> getDegrees(){
    //    return SI.loadDegrees(2);
    //}


    /*Constructor and Initialisation*/
    public StudentUser(Student profile){
        this.profile = profile;
        FindAttributeofSession();
    }
}