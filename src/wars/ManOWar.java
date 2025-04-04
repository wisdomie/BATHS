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
    private int cannonDecks;
    private int marines;
    private int commissionFee;
    private String shipType;
    
    public ManOWar (String name, String captain, int battleSkill, int cannonDecks, int marines) {
        super(name, captain, battleSkill);
        this.cannonDecks = cannonDecks;
        this.marines = marines;
        shipType = "ManOWar";
        calculateCommissionFee();
    }

    public int getCannonDecks() {
        return cannonDecks;
    }

    public int getNoMarines() {
        return marines;

    }     

    @Override
    public String canFightEncounter(EncounterType encounter) {
        if(encounter == EncounterType.SKIRMISH){
            return "ManOWar " + name + " can't fight in skirmish";
        }
        else{
            return "ManOWar " + name + " can fight in encounter";
        }
    }

    public void calculateCommissionFee() {
        if (cannonDecks == 2) {
            commissionFee = 300;
        }
        else {
            commissionFee = 500;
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