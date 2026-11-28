import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

//creates a Career registry which can be added to later during run time by a career advisor
public class CareerRegistry {
    private final Map<Integer, Career> careers = new HashMap<>();

    public void addCareer(Career career) {
        careers.put(career.getId(), career);   // replaces if the id already exists
    }

    public void removeCareer(int id) {
        careers.remove(id);
    }

    public Career getCareer(int id) {
        return careers.get(id);   // null if not found
    }

    public Map<Integer, Career> getAllCareers() {
        return Collections.unmodifiableMap(careers);
    }



    //maps the Career with the students calculated suitability score
    public Map<Career, Integer> calculateScores(Student student) {
        Map<Career, Integer> scores = new HashMap<>();

        for (Career career : careers.values()) {
            scores.put(career, student.SuitabilityScoreCalculator(career.getRequirements()));
        }

        return scores;
    }
}