/**
 * Interface for crew members capable of activating combat boosts.
 * Implementing classes can enhance ship performance temporarily.
 * 
 * @author Space Combat Simulator
 * @version 1.0
 */
public interface Boostable {
    
    /**
     * Activates a temporary boost to ship systems.
     * 
     * @return the duration of the boost in seconds
     */
    int activateBoost();
    
    /**
     * Checks if boost is currently available (not on cooldown).
     * 
     * @return true if boost can be activated
     */
    boolean isBoostAvailable();
}