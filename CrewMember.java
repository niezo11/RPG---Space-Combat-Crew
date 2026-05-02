/**
 * Abstract base class for ship crew members.
 * Provides common identity and experience fields.
 *
 * @author Space Combat Simulator
 * @version 1.0
 */
public abstract class CrewMember {
    private final String name;
    private final int experienceLevel;

    public CrewMember(String name, int experienceLevel) {
        this.name = name;
        this.experienceLevel = Math.max(1, Math.min(10, experienceLevel));
    }

    public String getName() {
        return name;
    }

    public int getExperienceLevel() {
        return experienceLevel;
    }

    @Override
    public String toString() {
        return name + " (Level " + experienceLevel + ")";
    }
}
