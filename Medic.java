/**
 * Represents a medical officer responsible for crew health and emergency triage.
 * Medics can stabilize injured crew members and provide battlefield medical aid.
 */
public class Medic extends CrewMember implements Repairable {
    
    private int medicalSupplies;
    private int patientsTreated;
    
    /**
     * Constructs a new Medic.
     * 
     * @param name the medic's name
     * @param hp initial health points
     * @param medicalSupplies initial supply of medical kits
     */
    public Medic(String name, int hp, int medicalSupplies) {
        super(name, hp, "Medic");
        this.medicalSupplies = medicalSupplies;
        this.patientsTreated = 0;
    }
    
    @Override
    public void useAbility() {
        System.out.println(getName() + " deploys emergency medical drone! Crew stabilized!");
        patientsTreated++;
    }
    
    @Override
    public String describeRole() {
        return getName() + " is the Medic — provides emergency medical aid, treats wounded crew, " +
               "and maintains life support systems. Patients treated: " + patientsTreated;
    }
    
    @Override
    public int repairShip(int amount) {
        // Medics repair life support systems (counts as ship repair)
        if (medicalSupplies <= 0) {
            System.out.println(getName() + " is out of medical supplies!");
            return 0;
        }
        
        int lifeSupportRepair = amount / 2;
        medicalSupplies--;
        System.out.println(getName() + " restores life support systems for " + lifeSupportRepair + 
                          " integrity! (Supplies: " + medicalSupplies + " remaining)");
        return lifeSupportRepair;
    }
    
    @Override
    public int getRepairCapability() {
        return medicalSupplies > 0 ? 7 : 0;
    }
    
    // Getters and Setters
    
    public int getMedicalSupplies() {
        return medicalSupplies;
    }
    
    public void setMedicalSupplies(int medicalSupplies) {
        this.medicalSupplies = Math.max(0, medicalSupplies);
    }
    
    public int getPatientsTreated() {
        return patientsTreated;
    }
}