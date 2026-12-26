package Session;

import java.util.List;

public class CareerCompare {
    private Career career;
    private int SuitScore;
    private int GapCount;
    private List<String> missingSkills;


    public Career getCareer() {return career;}
    public String getCareerName() {return career.getCareerName();}
    public int getSuitScore() {return SuitScore;}
    public int getGapCount() {return GapCount;}
    public List<String> getMissingSkills() {return missingSkills;}
    public int getMatchedCount() {return career.getRequirements().getSkills().size() - GapCount;}
    public String getMissingText() {return missingSkills.isEmpty() ? "None" : String.join(", ", missingSkills);}



    public CareerCompare(Career career, int SuitScore, List<String> missingSkills) {
        this.career = career;
        this.SuitScore = SuitScore;
        this.GapCount = missingSkills.size();
        this.missingSkills = missingSkills;
    }
}
