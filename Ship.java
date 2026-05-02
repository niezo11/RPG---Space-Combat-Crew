/**
 * Represents a combat ship with hull integrity and repair support.
 * The ship can be damaged in battle and restored by repair-capable crew.
 *
 * @author Space Combat Simulator
 * @version 1.0
 */
public class Ship {
    private final String name;
    private final int maxHull;
    private int hullIntegrity;

    public Ship(String name, int maxHull) {
        this.name = name;
        this.maxHull = Math.max(50, maxHull);
        this.hullIntegrity = this.maxHull;
    }

    public String getName() {
        return name;
    }

    public int getMaxHull() {
        return maxHull;
    }

    public int getHullIntegrity() {
        return hullIntegrity;
    }

    public void takeDamage(int amount) {
        if (amount <= 0) {
            return;
        }
        hullIntegrity = Math.max(0, hullIntegrity - amount);
    }

    public int applyRepair(int amount) {
        if (amount <= 0 || hullIntegrity >= maxHull) {
            return 0;
        }

        int repairApplied = Math.min(amount, maxHull - hullIntegrity);
        hullIntegrity += repairApplied;
        return repairApplied;
    }

    public int repair(Repairable crew, int amount) {
        return applyRepair(crew.repairShip(amount));
    }

    public String getStatus() {
        return String.format("%s hull: %d/%d", name, hullIntegrity, maxHull);
    }
}
