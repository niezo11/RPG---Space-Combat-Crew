/**
 * Represents a weapons specialist responsible for ship offense.
 * Gunners manage turret systems and ammunition reserves.
 */
public class Gunner extends CrewMember implements Boostable {
    
    private String weaponType;
    private int ammo;
    
    /**
     * Constructs a new Gunner.
     * 
     * @param name the gunner's name
     * @param hp initial health points
     * @param weaponType the primary weapon system type
     * @param ammo initial ammunition count
     */
    public Gunner(String name, int hp, String weaponType, int ammo) {
        super(name, hp, "Gunner");
        this.weaponType = weaponType;
        this.ammo = ammo;
    }
    
    @Override
    public void useAbility() {
        if (ammo > 0) {
            ammo--;
            System.out.println(getName() + " fires " + weaponType + "! Ammo remaining: " + ammo);
        } else {
            System.out.println(getName() + " is out of ammo! Reload required!");
        }
    }
    
    @Override
    public String describeRole() {
        return getName() + " is the Gunner — operates " + weaponType + 
               " turrets, manages ammunition reserves (" + ammo + " rounds remaining).";
    }
    
    @Override
    public int activateBoost() {
        System.out.println(getName() + " overloads weapon capacitors! Double damage for 5 seconds!");
        return 5;
    }
    
    @Override
    public boolean isBoostAvailable() {
        return ammo >= 5;
    }
    
    // Getters and Setters
    
    public String getWeaponType() {
        return weaponType;
    }
    
    public void setWeaponType(String weaponType) {
        this.weaponType = weaponType;
    }
    
    public int getAmmo() {
        return ammo;
    }
    
    public void setAmmo(int ammo) {
        this.ammo = Math.max(0, ammo);
    }
}