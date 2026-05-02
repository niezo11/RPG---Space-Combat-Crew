import java.util.ArrayList;

/**
 * Driver class demonstrating polymorphism with the Space Combat Crew hierarchy.
 * Creates a mixed crew, stores them polymorphically, and processes them uniformly.
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           SPACE COMBAT CREW — DEPLOYMENT LOG               ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // STEP 1: Create characters (instantiate concrete subclasses)
        System.out.println("▶ STEP 1: Creating crew members...\n");
        
        Pilot pilot = new Pilot("Jax 'Viper' Kael", 85, 950);
        Gunner gunner = new Gunner("Sera 'Lock-on' Voss", 72, "Plasma Cannon", 50);
        Engineer engineer = new Engineer("Torin 'Wrench' Molloy", 90, 8);
        Medic medic = new Medic("Elara 'Patch' Venn", 78, 5);
        
        System.out.println("  ✓ " + pilot.getName() + " assigned as Pilot");
        System.out.println("  ✓ " + gunner.getName() + " assigned as Gunner");
        System.out.println("  ✓ " + engineer.getName() + " assigned as Engineer");
        System.out.println("  ✓ " + medic.getName() + " assigned as Medic\n");
        
        // STEP 2: Store in polymorphic collection
        System.out.println("▶ STEP 2: Storing crew in polymorphic ArrayList<CrewMember>...\n");
        
        ArrayList<CrewMember> crew = new ArrayList<>();
        crew.add(pilot);
        crew.add(gunner);
        crew.add(engineer);
        crew.add(medic);
        
        System.out.println("  ✓ Party assembled: " + crew.size() + " crew members\n");
        
        // STEP 3: Polymorphic loop — call overridden methods
        System.out.println("▶ STEP 3: Polymorphic ability demonstration...\n");
        
        for (CrewMember member : crew) {
            System.out.println("  ─────────────────────────────────────────");
            System.out.println("  Processing: " + member);
            System.out.println("  " + member.describeRole());
            System.out.print("  Ability: ");
            member.useAbility();  // Polymorphic dispatch!
            System.out.println();
        }
        
        // STEP 4: Interface-specific actions with instanceof
        System.out.println("▶ STEP 4: Interface-specific actions (instanceof + downcasting)...\n");
        
        int totalRepair = 0;
        int boostersReady = 0;
        int repairersReady = 0;
        
        for (CrewMember member : crew) {
            // Check for Repairable interface
            if (member instanceof Repairable) {
                Repairable repairer = (Repairable) member; 
                repairersReady++;
                System.out.println("  🔧 " + member.getName() + " is Repairable (capability: " + 
                                  repairer.getRepairCapability() + ")");
                int repaired = repairer.repairShip(20);
                totalRepair += repaired;
                System.out.println("     Repaired " + repaired + " hull integrity\n");
            }
            
            // Check for Boostable interface
            if (member instanceof Boostable) {
                Boostable booster = (Boostable) member;
                if (booster.isBoostAvailable()) {
                    boostersReady++;
                    System.out.println("  🚀 " + member.getName() + " is Boostable and READY");
                    int duration = booster.activateBoost();
                    System.out.println("     Boost active for " + duration + " seconds\n");
                } else {
                    System.out.println("  🚀 " + member.getName() + " is Boostable but on cooldown\n");
                }
            }
        }
        
        // Recharge demonstration (concrete method from abstract class)
        System.out.println("▶ STEP 5: Energy recharge cycle...\n");
        for (CrewMember member : crew) {
            if (member.getHp() < 100) {
                System.out.print("  ");
                member.recharge();
            }
        }
        System.out.println();
        
        // STEP 6: Party summary
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                  MISSION SUMMARY REPORT                    ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        
        int totalHp = 0;
        int boostableCount = 0;
        int repairableCount = 0;
        boolean allAlive = true;
        
        for (CrewMember member : crew) {
            totalHp += member.getHp();
            if (member instanceof Boostable) boostableCount++;
            if (member instanceof Repairable) repairableCount++;
            if (member.getHp() <= 0) allAlive = false;
        }
        
        double avgHp = (double) totalHp / crew.size();
        boolean missionReady = allAlive && avgHp > 50;
        
        System.out.printf("║  Total Party Size:        %d crew members%-17s║%n", crew.size(), "");
        System.out.printf("║  Total HP Pool:           %d / %d%-20s║%n", totalHp, crew.size() * 100, "");
        System.out.printf("║  Average HP:              %.1f%%%-26s║%n", avgHp, "");
        System.out.printf("║  Boost-capable crew:      %d%-29s║%n", boostableCount, "");
        System.out.printf("║  Repair-capable crew:     %d%-29s║%n", repairableCount, "");
        System.out.printf("║  Total hull repaired:     %d points%-23s║%n", totalRepair, "");
        System.out.printf("║  Boosters ready:          %d%-29s║%n", boostersReady, "");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.printf("║  PARTY STATUS: %-43s║%n", missionReady ? "✓ MISSION READY" : "✗ NOT READY");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}