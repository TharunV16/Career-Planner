
public class Skill {
    private String name;
    private String proficiencyLevel;
    private String evidence;
    private String usageContext;

    public Skill(String name, String proficiencyLevel, String evidence, String usageContext) {
        this.name = name;
        this.proficiencyLevel = proficiencyLevel;
        this.evidence = evidence;
        this.usageContext = usageContext;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProficiencyLevel() {
        return proficiencyLevel;
    }

    public void setProficiencyLevel(String proficiencyLevel) {
        this.proficiencyLevel = proficiencyLevel;
    }

    public String getEvidence() {
        return evidence;
    }

    public void setEvidence(String evidence) {
        this.evidence = evidence;
    }

    public String getUsageContext() {
        return usageContext;
    }

    public void setUsageContext(String usageContext) {
        this.usageContext = usageContext;
    }

    public String toString() {
        return name + "|" + proficiencyLevel + "|" + evidence + "|" + usageContext;
    }

    public String toDisplayString() {
        return "Skill: " + name + " | Level: " + proficiencyLevel + " | Evidence: " + evidence + " | Context: " + usageContext;
    }
}
