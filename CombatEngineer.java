/**
 * A dual-role crew member who can both repair and boost ship systems.
 * Combat engineers are valuable for quick support during battle.
 *
 * @author Space Combat Simulator
 * @version 1.0
 */
public class CombatEngineer extends CrewMember implements Repairable, Boostable {
    private boolean boostAvailable = true;
    private static final int BASE_BOOST_DURATION = 6;

    public CombatEngineer(String name, int experienceLevel) {
        super(name, experienceLevel);
    }

    @Override
    public int repairShip(int amount) {
        int capability = getRepairCapability();
        int maxRepair = capability * 5;
        return Math.min(Math.max(amount, 0), maxRepair);
    }

    @Override
    public int getRepairCapability() {
        return getExperienceLevel();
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
