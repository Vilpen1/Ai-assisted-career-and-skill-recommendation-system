import java.util.*;

//A registry designed to store all the development resources, can be added during runtime, only by the career advisor
public class ResourceRegistry {
    private final Map<Integer, DevelopmentResource> resources = new HashMap<>();

    public void addResource(DevelopmentResource resource) {
        resources.put(resource.getId(), resource);
    }

    public void removeResource(int id) {
        resources.remove(id);
    }

    public DevelopmentResource getResource(int id) {
        return resources.get(id);
    }

    public Collection<DevelopmentResource> getAllResources() {
        return Collections.unmodifiableCollection(resources.values());
    }

    // resources that develop a particular skill
    public List<DevelopmentResource> findBySkill(Skill skill) {
        List<DevelopmentResource> result = new ArrayList<>();
        for (DevelopmentResource r : resources.values()) {
            if (r.developsSkill(skill)) {  //checks to see if the particular resource can develop the skill given
                result.add(r);
            }
        }
        return result; //returns a list of resources that match to help develop that particular skill
    }

    // resources that help with any of the given skills, allows for a set of skills to be given instead of just one
    public List<DevelopmentResource> findBySkills(Set<Skill> skills) {
        List<DevelopmentResource> result = new ArrayList<>();
        for (DevelopmentResource r : resources.values()) {
            for (Skill s : skills) {
                if (r.developsSkill(s)) {
                    result.add(r);
                    break;   // already matched, don't add twice
                }
            }
        }
        return result;
    }
}
