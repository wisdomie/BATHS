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
    final private boolean hasPinnace; 

    public Frigate(String name, int cannons, boolean hasPinnace, String captain, int battleSkill) {
        super(name, captain, battleSkill);
        this.cannons = cannons;
        this.hasPinnace = hasPinnace;
        setCommissionFee(cannons * 10);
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
    
    @Override
    public boolean canFightEncounter(EncounterType encounter) {
        return !(encounter == EncounterType.BLOCKADE && !hasPinnace);
    }

    @Override
    public String toString() {
        return "Frigate{" +
                "name='" + getName() + '\'' +
                ", cannons=" + cannons +
                ", hasPinnace=" + hasPinnace +
                ", captain='" + getCaptain() + '\'' +
                ", battleSkill=" + getBattleSkill() +
                '}';
    }
        
}
