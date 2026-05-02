// ============================================
// Pilot.java - Concrete subclass
// ============================================

/**
 * Represents a ship pilot capable of evasive maneuvers and speed boosts.
 * Pilots control navigation and can activate afterburners for tactical advantage.
 */
public class Pilot extends CrewMember implements Boostable {
    
    private int shipSpeed;
    private boolean boostOnCooldown;
    
    /**
     * Constructs a new Pilot.
     * 
     * @param name the pilot's name
     * @param hp initial health points
     * @param shipSpeed the pilot's ship handling speed rating
     */
    public Pilot(String name, int hp, int shipSpeed) {
        super(name, hp, "Pilot");
        this.shipSpeed = shipSpeed;
        this.boostOnCooldown = false;
    }
    
    @Override
    public void useAbility() {
        System.out.println(getName() + " executes evasive barrel roll at speed " + shipSpeed + "!");
    }
    
    @Override
    public String describeRole() {
        return getName() + " is the Pilot — controls navigation, executes evasive maneuvers, " +
               "and manages ship velocity. Current handling speed: " + shipSpeed;
    }
    
    @Override
    public int activateBoost() {
        if (!boostOnCooldown) {
            boostOnCooldown = true;
            System.out.println(getName() + " ignites afterburners! Speed doubled for 10 seconds!");
            return 10;
        }
        System.out.println(getName() + ": Afterburners still cooling down!");
        return 0;
    }
    
    @Override
    public boolean isBoostAvailable() {
        return !boostOnCooldown;
    }
    
    // Getters and Setters
    
    public int getShipSpeed() {
        return shipSpeed;
    }
    
    public void setShipSpeed(int shipSpeed) {
        this.shipSpeed = shipSpeed;
    }
    
    public boolean isBoostOnCooldown() {
        return boostOnCooldown;
    }
    
    public void setBoostOnCooldown(boolean boostOnCooldown) {
        this.boostOnCooldown = boostOnCooldown;
    }
}