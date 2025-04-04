/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;

/**
 *
 * @author Shrey Patel
 */

class Frigate extends Ship {
    private int cannons;
    private boolean hasPinnace; 
    private String shipType;

    public Frigate(String name, String captain, int battleSkill, int cannons, boolean hasPinnace) {
        super(name, captain, battleSkill);
        this.cannons = cannons;
        this.hasPinnace = hasPinnace;
        shipType = "Frigate";
        calculateCommissionFee();
    }

    public int getCannons() {
        return cannons;
    }

    public boolean hasPinnace() {
        return hasPinnace;
    }

    public void setCannons(int cannons) {
        this.cannons = cannons;
    }
    

    public void calculateCommissionFee() {
        setCommissionFee(cannons * 10);
    }

    @Override
    public String canFightEncounter(EncounterType encounter) {
        if(encounter == EncounterType.BLOCKADE && !hasPinnace){
            return "Frigate " + name + " can't fight in a blockade";
        }
        else{
            return "Frigate " + name + " can fight in encounter";
        }
    }

    @Override
    public String toString() {
        return "\nShip:" + name + 
               ", Ship Type:" + shipType +
               ", Captain:" + captain + 
               ", Battle Skill:" + battleSkill + 
               ", Cannons:" + cannons + 
               ", Has Pinnace:" + hasPinnace + 
               ", State:" + shipState + 
               ", Commission Fee:" + commissionFee;
    }
        
}
