package Session;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RecommendHistory {
    private int HID;
    private int SID;
    private int SuitScore;
    private int matched;
    private int missing;
    private LocalDateTime generatedDate;
    private Career career;

    public int getHID() {return HID;    }
    public int getSID() {return SID;}
    public Career getCareer() {return career;}
    public String getCareerName() {return career.getCareerName();}
    public int getSuitScore() {return SuitScore;}
    public int getMatched() {return matched;}
    public int getMissing() {return missing;}
    public LocalDateTime getGeneratedDate() {return generatedDate;}
    public String getGeneratedText() {
        return generatedDate == null ? "" : generatedDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm"));
    }

    public RecommendHistory(int HID, int SID, Career career ,int SuitScore, int matched, int missing,
                            LocalDateTime generatedDate) {
        this.HID = HID;
        this.SID = SID;
        this.career= career;
        this.SuitScore = SuitScore;
        this.matched = matched;
        this.missing = missing;
        this.generatedDate = generatedDate;
    }

}
