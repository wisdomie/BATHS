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

    public ManOWar (String name, String captain, int battleSkill, int cannonDecks, int marines) {
        super(name, captain, battleSkill);
        this.cannonDecks = cannonDecks;
        this.marines = marines;
    }

    public int getCannonDecks() {
        return cannonDecks;
    }

    public int getNoMarines() {
        return marines;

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
               "\nState: " + shipState;
    }


}