/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;
import java.util.*;
 

/**
 *
 * @author reemabuabbas
 */
abstract class ManOWar extends Ship{
    protected int cannonDecks;
    protected int marines;
    protected int cannons;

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

    public boolean canFightEncounter(EncounterType encounter) {
        if (encounter == EncounterType.SKIRMISH) {
            return false;
        }
        else {
            return true;
        }
    }

    public void calculateCommissionFee() {
        if (cannonDecks > 2) {
            commissionFee = 300;
        }
        else {
            commissionFee = 500;
        }
    }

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