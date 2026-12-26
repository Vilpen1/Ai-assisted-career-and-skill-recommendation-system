package Service;

import Session.Requirements;
import Session.Skill;
import Session.SkillProgress;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
* An attribute of Student
*
* Associates A Degree with certain Skills
*
* Attached to the student class as one of it attributes,
*
 *
 * students will be able to add/edit/remove skills/Degrees.
 * this will also be used to generate a career suitability score
 *
 * CalculateGaps is a List that is the exact same as Skill Missing
 * It is a conversion to follow Hashset -> List -> Hashset Logic with DB storage and Retrieval
 *
 * Skill missing -> HashSet of skills Student doesn't have in relation to Career Profile
 * Skill match -> HashSet of skills student has in relation to a selected Career Profile*/

public class CareerUtilityService {

    //Displayed Degrees
    public static final List<String> DEGREES =
            List.of("ComputerScience", "BioMed", "Mathematics", "English");

    public static final int MAX_LEVEL = 10; //Level range


    /*Suitability and Gaps*/
    public static int calcSuitScore(List<SkillProgress> sSkill,Requirements required){

        int rSkillCount = required.getSkills().size(); //Count of the Required Skills for A Career Profile
        int mSkillCount = SkillMatch(sSkill,required).size();
        if (rSkillCount == 0){
            return 0;
        }
        return (int)(((double)mSkillCount/ rSkillCount)*100);
    } //returns a percentage of your number of matched skills against the Requirements

    public static List<String> calulateGaps(List<SkillProgress>sSkill,Requirements required){
        List<String> gaps = new ArrayList<>();
        for (Skill skill:SkillMissing(sSkill,required)){
            gaps.add(skill.getSkillName());
        }
        return gaps;
    } // Returns a list showing all the skills that the Student doesn't have in relation to the Selected Career Profile


    /* Helper Methods */
    private static HashSet<Skill> SkillMatch(List<SkillProgress> studentSkills, Requirements careerRequirements) {
        HashSet<Skill> match = new HashSet<>(); //creates an empty set
        for (Skill rSkill : careerRequirements.getSkills()) { //loops over every skill in the requirements will show what/ identifies what skills the student matches with compared to the given requirement
            for (SkillProgress progress : studentSkills) {
                if (progress.getSkill().equals(rSkill)) {
                    match.add(rSkill);
                }
            }
        }
        return match;
    }
    private static Set<Skill> SkillMissing(List<SkillProgress> sSkills,Requirements careerRequirements) {
        Set<Skill> missing = new HashSet<>(careerRequirements.getSkills());
        missing.removeAll(SkillMatch(sSkills,careerRequirements));//filers all the skills from with requirements
        return missing;
    }
    //Thank you, Fair

    /*        Constructors            */
    public CareerUtilityService() {}
    //create an empty set of skills
}