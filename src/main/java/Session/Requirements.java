package Session;

import java.util.HashSet;

public class Requirements {
    private HashSet<Skill> skills;
    private HashSet<String> rDegrees;

    public void addSkill(Skill skill){
        skills.add(skill);
    }
    public void addDegree(String degree){
        rDegrees.add(degree);
    }

    public HashSet<Skill> getSkills(){return skills;}
    public HashSet<String> getDegrees(){return rDegrees;}

    public Requirements(){
        skills = new HashSet<>();
        rDegrees = new HashSet<>();
    }

    public Requirements(HashSet<Skill> skills, HashSet<String> rDegrees) {
        this.skills = skills;
        this.rDegrees = rDegrees;
    }
}
