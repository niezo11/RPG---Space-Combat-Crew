/**
 * Represents an engineering officer responsible for ship maintenance and repairs.
 * Engineers can restore hull integrity and improve system efficiency.
 */
public class Engineer extends CrewMember implements Repairable {
    
    private int repairSkill;
    private int repairKits;
    
    /**
     * Constructs a new Engineer.
     * 
     * @param name the engineer's name
     * @param hp initial health points
     * @param repairSkill the engineer's repair proficiency (1-10)
     */
    public Engineer(String name, int hp, int repairSkill) {
        super(name, hp, "Engineer");
        this.repairSkill = Math.max(1, Math.min(10, repairSkill));
        this.repairKits = 3;
    }
    
    @Override
    public void useAbility() {
        System.out.println(getName() + " reroutes power to critical systems! Efficiency increased!");
    }
    
    @Override
    public String describeRole() {
        return getName() + " is the Engineer — maintains hull integrity, repairs subsystems, " +
               "and manages power distribution. Repair skill: " + repairSkill + "/10";
    }
    
    @Override
    public int repairShip(int amount) {
        if (repairKits <= 0) {
            System.out.println(getName() + " has no repair kits remaining!");
            return 0;
        }
        
        int effectiveRepair = amount * repairSkill / 5;
        repairKits--;
        System.out.println(getName() + " repairs ship hull for " + effectiveRepair + 
                          " points! (Repair kits: " + repairKits + " remaining)");
        return effectiveRepair;
    }
    
    @Override
    public int getRepairCapability() {
        return repairSkill;
    }
    
    // Getters and Setters
    
    public int getRepairSkill() {
        return repairSkill;
    }
    
    public void setRepairSkill(int repairSkill) {
        this.repairSkill = Math.max(1, Math.min(10, repairSkill));
    }
    
    public int getRepairKits() {
        return repairKits;
    }
    
    public void setRepairKits(int repairKits) {
        this.repairKits = Math.max(0, repairKits);
    }
}