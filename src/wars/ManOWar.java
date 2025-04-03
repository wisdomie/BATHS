/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;
/**
 *
 * @author reemabuabbas
 */
public class ManOWar extends Ship{
    final private int cannonDecks;
    final private int marines;
    final private int cannons;

    public ManOWar (String name, String captain, int battleSkill, int cannonDecks, int marines, int cannons) {
        super(name, captain, battleSkill);
        this.cannonDecks = cannonDecks;
        this.marines = marines;
        this.cannons = cannons;
    }

    public int getCannonDecks() {
        return cannonDecks;
    }

    public int getNoMarines() {
        return marines;

    }

    public int getCannons() {
        return cannons;
    }       

    @Override
    public boolean canFightEncounter(EncounterType encounter) {
        return !(encounter == EncounterType.SKIRMISH);
    }

    public void calculateCommissionFee() {
        if (cannonDecks > 2) {
            commissionFee = 300;
        }
        else {
            commissionFee = 500;
        }
    }

    @Override
    public String toString() {
        return "Ship: " + name + 
               "\nCaptain: " + captain + 
               "\nBattle Skill: " + battleSkill + 
               "\nCannon Decks: " + cannonDecks + 
               "\nMarines: " + marines + 
               "\nCannons: " + cannons + 
               "\nState: " + shipState;
    }


}