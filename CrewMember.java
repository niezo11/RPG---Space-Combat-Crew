// ============================================
// CrewMember.java - Abstract base class
// ============================================

/**
 * Abstract base class representing a crew member aboard a combat vessel.
 * All crew members have a name, health points, and role designation.
 * Subclasses must implement their unique abilities and role descriptions.
 * 
 * @author Space Combat Simulator
 * @version 1.0
 */
public abstract class CrewMember {
    
    private String name;
    private int hp;
    private String role;
    
    /**
     * Constructs a new CrewMember with specified attributes.
     * 
     * @param name the crew member's name
     * @param hp initial health points (0-100)
     * @param role the crew member's role designation
     */
    public CrewMember(String name, int hp, String role) {
        this.name = name;
        this.hp = Math.max(0, Math.min(100, hp));
        this.role = role;
    }
    
    /**
     * Recharges the crew member's energy systems.
     * Restores 25 HP, capped at maximum of 100.
     */
    public void recharge() {
        int oldHp = this.hp;
        this.hp = Math.min(100, this.hp + 25);
        System.out.println(name + " recharges energy: " + oldHp + " -> " + this.hp + " HP");
    }
    
    /**
     * Uses the crew member's unique ability.
     * Implementation varies by subclass specialization.
     */
    public abstract void useAbility();
    
    /**
     * Describes the crew member's specific role and responsibilities.
     * 
     * @return a detailed description of the role
     */
    public abstract String describeRole();
    
    // Getters and Setters
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getHp() {
        return hp;
    }
    
    public void setHp(int hp) {
        this.hp = Math.max(0, Math.min(100, hp));
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s (HP: %d/%d)", role, name, hp, 100);
    }
}