/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package wars;

/**
 *
 * @author wisdomizevbigie
 */
public class EncounterTester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Encounter encounter1 = new Encounter(1, EncounterType.BATTLE, "Trafalgar", 3, 300);
        System.out.println("\n" + encounter1.toString());

        Encounter encounter2 = new Encounter(2, EncounterType.SKIRMISH, "Brelle Isle", 3, 120);
        System.out.println("\n" + encounter2.toString());

        Encounter encounter3 = new Encounter(3, EncounterType.BLOCKADE, "Brest", 3, 150);
        System.out.println("\n" + encounter3.toString());

    }
    
}
