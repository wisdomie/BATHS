/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;
/**
 * A specialized ship class representing a ManOWar in the project.
 * ManOWars are large warships with multiple cannon decks and marines.
 * They cannot participate in skirmishes but are effective in other encounters.
 * @author reemabuabbas
 */
public class ManOWar extends Ship{
    private int cannonDecks;
    private int marines;
    private String shipType;
    
    public ManOWar (String name, String captain, int battleSkill, int cannonDecks, int marines) {
        super(name, captain, battleSkill);
        this.cannonDecks = cannonDecks;
        this.marines = marines;
        shipType = "ManOWar";
        calculateCommissionFee();
    }

    /**
     * @return The number of cannon decks on the ship
     */
    public int getCannonDecks() {
        return cannonDecks;
    }

    /**
     * @return The number of marines onboard
     */
    public int getNoMarines() {
        return marines;
    }     

    @Override
    public boolean canFightEncounter(EncounterType encounter) {
        return !(encounter == EncounterType.SKIRMISH);
    }

    /**
     * Calculates the commission fee based on the number of cannon decks.
     * Fee is 300 for 2 decks, 500 for 3 decks.
     */
    public void calculateCommissionFee() {
        if (cannonDecks == 2) {
            setCommissionFee(300);
        }
        else {
            setCommissionFee(500);
        }
    }

    @Override
    public String toString() {
        return "\nShip:" + name + 
               ", Ship Type:" + shipType +
               ", Captain:" + captain + 
               ", Battle Skill:" + battleSkill + 
               ", Cannon Decks:" + cannonDecks + 
               ", Marines:" + marines + 
               ", State:" + shipState + 
               ", Commission Fee:" + commissionFee;
    }


}