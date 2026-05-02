/**
 * Demo entry point for the ship crew simulation.
 * Creates a ship and sample crew members, then exercises repair and boost behavior.
 *
 * @author Space Combat Simulator
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        Ship cruiser = new Ship("Aegis", 120);
        Engineer engineer = new Engineer("Iris", 8);
        Pilot pilot = new Pilot("Nova", 7);
        CombatEngineer tech = new CombatEngineer("Vega", 6);

        System.out.println("=== Space Combat Crew Simulation ===");
        System.out.println(cruiser.getStatus());

        cruiser.takeDamage(45);
        System.out.println("\nThe ship takes damage.");
        System.out.println(cruiser.getStatus());

        int repairAmount = engineer.repairShip(30);
        int appliedRepair = cruiser.repair(repairAmount);
        System.out.printf("%s repairs %d hull points.\n", engineer, appliedRepair);
        System.out.println(cruiser.getStatus());

        if (pilot.isBoostAvailable()) {
            int boostDuration = pilot.activateBoost();
            System.out.printf("%s activates a boost for %d seconds.\n", pilot, boostDuration);
        }

        int combatRepair = tech.repairShip(22);
        int combatApplied = cruiser.repair(combatRepair);
        System.out.printf("%s supports repairs for %d hull points.\n", tech, combatApplied);
        System.out.println(cruiser.getStatus());

        if (tech.isBoostAvailable()) {
            int boostDuration = tech.activateBoost();
            System.out.printf("%s activates a system boost for %d seconds.\n", tech, boostDuration);
        }

        System.out.println("\nFinal ship status:");
        System.out.println(cruiser.getStatus());
    }
}
