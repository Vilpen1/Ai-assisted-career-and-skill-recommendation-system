package Session;

import java.util.Objects;

public class Skill {
    private int SkillID; //refactor SQL code
    private String SkillName;

    public int getSkillID() {return SkillID;}
    public String getSkillName() {return SkillName;}

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Skill skill)){
            return false;
        }
        return SkillID == skill.SkillID;
    }
    @Override
    public int hashCode() {
        return Objects.hash(SkillID);
    }
    @Override
    public String toString() {
        return SkillName;
    }

    public Skill(int skillID, String skillName){
        this.SkillID = skillID;
        this.SkillName = skillName;
    }
}
