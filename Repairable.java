/**
 * Interface for crew members capable of repairing the ship.
 * Implementing classes can restore hull integrity during combat.
 * 
 * @author Space Combat Simulator
 * @version 1.0
 */
public interface Repairable {
    
    /**
     * Repairs the ship's hull by the specified amount.
     * 
     * @param amount the amount of hull integrity to restore
     * @return the actual amount repaired (may be limited by max capacity)
     */
    int repairShip(int amount);
    
    /**
     * Returns the current repair capability level.
     * 
     * @return repair skill level from 1-10
     */
    int getRepairCapability();
}