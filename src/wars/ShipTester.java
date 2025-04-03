/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package wars;

/**
 *
 * @author wisdomizevbigie
 */
public class ShipTester {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ManOWar ship = new ManOWar("Victory", "Alan", 100, 3, 30);
        System.out.println("\n" + ship.toString());

        ManOWar ship2 = new ManOWar("Endeavour", "Col Cannon", 100, 2, 20);
        System.out.println("\n" + ship2.toString());
        
        Frigate ship3 = new Frigate("Sophie", "Ben Baggins", 8, 16, true);
        System.out.println("\n" + ship3.toString());
        
        Sloop ship4 = new Sloop("Arrow", "Dan Dare", 5, 150, true);
        System.out.println("\n" + ship4.toString());

        Frigate ship5 = new Frigate("No Pinnace", "Ben Baggin", 8, 16, false);
        System.out.println("\n" + ship5.toString());
    
        

        
        System.out.println("\n" + ship4.canFightEncounter(EncounterType.BLOCKADE));
        System.out.println("\n" + ship2.canFightEncounter(EncounterType.SKIRMISH));
        System.out.println("\n" + ship3.canFightEncounter(EncounterType.BLOCKADE));
        System.out.println("\n" + ship5.canFightEncounter(EncounterType.BLOCKADE));
    }
    
}
