package Sessions;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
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



    //maps all the Careers in the registry with the students calculated suitability score
    public Map<Career, Integer> calculateScores(Student student) {
        Map<Career, Integer> scores = new HashMap<>();

        for (Career career : careers.values()) {
            scores.put(career, student.SuitabilityScoreCalculator(career.getRequirements()));
        }

        return scores;
    }

    //Maps the students career shortlist with a calculated suitability score
    public Map<Career, Integer> scoreShortlist(Student student) {
        Map<Career, Integer> scores = new LinkedHashMap<>();

        for (int id : student.studentProfile.getShortlistIds()) {
            Career career = careers.get(id);
            if (career != null) {                  // skip careers the admin has deleted
                scores.put(career, student.SuitabilityScoreCalculator(career.getRequirements()));
            }
        }
        return scores;
    }
}