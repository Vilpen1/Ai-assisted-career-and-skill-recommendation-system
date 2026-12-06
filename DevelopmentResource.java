import java.util.Collections;
import java.util.Set;
import java.util.EnumSet;

//Created by the career advisor, and used by the student to help develop their skills
public class DevelopmentResource {
    private int id;
    private String resourceTitle;
    private String resourceDescription;
    private ResourceType type;
    private Set<Skill>skillsDeveloped;//what skill said resource should develop

    //only the career advisor will be able to create a development resource/ edit/ remove them
    public DevelopmentResource(int id, String resourceTitle, String resourceDescription, ResourceType type, Set<Skill> skillsDeveloped) {
        this.id = id;
        this.resourceTitle = resourceTitle;
        this.resourceDescription = resourceDescription;
        this.type = type;
        this.skillsDeveloped = skillsDeveloped;

    }

    //getters
    public int getId() { return id; }
    public String getTitle() { return resourceTitle; }
    public String getDescription() { return resourceDescription; }
    public ResourceType getType() { return type; }

    public Set<Skill> getSkillsDeveloped() {
        return Collections.unmodifiableSet(skillsDeveloped);
    }

    //check to see if the skill can get developed by the resource or not
    public boolean developsSkill(Skill skill) {
        return skillsDeveloped.contains(skill);
    }


}

