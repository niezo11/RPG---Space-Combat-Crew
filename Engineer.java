/**
 * A ship engineer specialized in repairing hull damage.
 * Engineers implement Repairable to restore ship integrity.
 *
 * @author Space Combat Simulator
 * @version 1.0
 */
public class Engineer extends CrewMember implements Repairable {

    public Engineer(String name, int experienceLevel) {
        super(name, experienceLevel);
    }

    @Override
    public int repairShip(int amount) {
        int capability = getRepairCapability();
        int maxRepair = capability * 6;
        return Math.min(Math.max(amount, 0), maxRepair);
    }

    @Override
    public int getRepairCapability() {
        return getExperienceLevel();
    }
}
