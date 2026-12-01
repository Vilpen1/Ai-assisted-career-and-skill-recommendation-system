package Sessions;

import database.Degree;
import database.Requirements;
import database.Skill;

import java.util.Collections;
import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.Set;

//This class will be attached to the student class as one of it attributes, students will be able to add/edit/remove skills/Degrees. this will also be used to generate a career suitability score
public class CareerProfile {
    private final Set<Skill> skills;
    private Degree degree;
    private final Set<Integer> shortlist = new LinkedHashSet<>();

    //create an empty set of skills
    public CareerProfile(Degree degree) {
        this.degree = degree;
        this.skills = EnumSet.noneOf(Skill.class);
    }

    //Adds the skills to the set, if any set was already given
    public CareerProfile(Degree degree, Set<Skill> skills) {
        this(degree);
        this.skills.addAll(skills);
    }

    //section for the students shortlist
    public boolean addToShortlist(int careerId) {
        return shortlist.add(careerId);        // false if already there
    }

    public boolean removeFromShortlist(int careerId) {
        return shortlist.remove(careerId);     // false if it wasn't there
    }

    //check for if a career is shortlisted or not
    public boolean isShortlisted(int careerId) {
        return shortlist.contains(careerId);
    }


    public Set<Integer> getShortlistIds() {
        return Collections.unmodifiableSet(shortlist);
    }




    public Set<Skill> SkillMatch(Requirements careerRequirements) {
        Set<Skill> match = EnumSet.noneOf(Skill.class); //creates an empty set
        for (Skill skill : careerRequirements.skills()) { //loops over every skill in the requirements will show what/ identifies what skills the student matches with compared to the given requirement
            if (this.hasSkill(skill)) {
                match.add(skill);
            }
        }
        return match;
    }

    public Set<Skill> SkillMissing(Requirements careerRequirements) {
        Set<Skill> missing = EnumSet.noneOf(Skill.class);
        missing.addAll(careerRequirements.skills());//adds all the skills from the requirements
        for (Skill skill : careerRequirements.skills()) { //loops over every skill in the requirements will show what/ identifies what skills the student is missing from the given requirements
            if (this.hasSkill(skill)) {
                missing.remove(skill); //Removes a skill from the set if the student has that skill
            }
        }
        return missing;
    }


    public void addSkill(Skill skill) {
        skills.add(skill);
    }

    public void removeSkill(Skill skill) {
        skills.remove(skill);
    }

    public boolean hasSkill(Skill skill) {
        return skills.contains(skill);
    }

    public Set<Skill> getSkills() {
        return Collections.unmodifiableSet(skills);
    }

    public Degree getDegree() {
        return degree;
    }

    public void setDegree(Degree degree) {
        this.degree = degree;
    }
}
