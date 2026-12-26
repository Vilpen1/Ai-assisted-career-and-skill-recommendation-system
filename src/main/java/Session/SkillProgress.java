package Session;

import java.time.LocalDateTime;

public class SkillProgress {
    private Skill skill;
    private int currentLvL;
    private int targetLvL;
    private LocalDateTime lastUpdated;

    public Skill getSkill() {return skill;}
    public String getSkillName() {return skill.getSkillName();}
    public int getCurrentLvL() {return currentLvL;}
    public int getTargetLvL() {return targetLvL;}
    public int getGap(){return targetLvL-currentLvL;}
    public LocalDateTime getLastUpdated() {return lastUpdated;}
    public void updateLevel(int newLevel){
        currentLvL = newLevel;
        lastUpdated = LocalDateTime.now();
    }

    public SkillProgress(Skill skill, int currentLvL, int targetLvL, LocalDateTime lastUpdated) {
        this.skill = skill;
        this.currentLvL = currentLvL;
        this.targetLvL = targetLvL;
        this.lastUpdated = lastUpdated;
    }
}
