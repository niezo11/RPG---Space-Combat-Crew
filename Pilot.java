/**
 * A ship pilot capable of activating short-term system boosts.
 * Pilots implement Boostable to improve ship performance in combat.
 *
 * @author Space Combat Simulator
 * @version 1.0
 */
public class Pilot extends CrewMember implements Boostable {
    private boolean boostAvailable = true;
    private static final int BASE_BOOST_DURATION = 8;

    public Pilot(String name, int experienceLevel) {
        super(name, experienceLevel);
    }

    @Override
    public int activateBoost() {
        if (!isBoostAvailable()) {
            return 0;
        }
        boostAvailable = false;
        return BASE_BOOST_DURATION + getExperienceLevel();
    }

    @Override
    public boolean isBoostAvailable() {
        return boostAvailable;
    }

    public void resetBoost() {
        boostAvailable = true;
    }
}
