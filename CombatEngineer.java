/**
 * A dual-role crew member who can both repair and boost ship systems.
 * Combat engineers are valuable for quick support during battle.
 *
 * @author Space Combat Simulator
 * @version 1.0
 */
public class CombatEngineer extends CrewMember implements Repairable, Boostable {
    private int repairSkill;
    private boolean boostAvailable = true;
    private static final int BASE_BOOST_DURATION = 6;

    public CombatEngineer(String name, int hp, int repairSkill) {
        super(name, hp, "Combat Engineer");
        this.repairSkill = Math.max(1, Math.min(10, repairSkill));
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + " deploys combat drones! Tactical advantage gained!");
    }

    @Override
    public String describeRole() {
        return getName() + " is the Combat Engineer — combines repair and boost capabilities for frontline support. Repair skill: " + repairSkill + "/10";
    }

    @Override
    public int repairShip(int amount) {
        int maxRepair = repairSkill * 5;
        return Math.min(Math.max(amount, 0), maxRepair);
    }

    @Override
    public int getRepairCapability() {
        return repairSkill;
    }

    @Override
    public int activateBoost() {
        if (!isBoostAvailable()) {
            return 0;
        }
        boostAvailable = false;
        return BASE_BOOST_DURATION + repairSkill;
    }

    @Override
    public boolean isBoostAvailable() {
        return boostAvailable;
    }

    public void resetBoost() {
        boostAvailable = true;
    }
}
