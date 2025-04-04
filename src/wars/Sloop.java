/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;

/**
 *
 * @author dylanbates
 */
public class Sloop extends Ship{
    private boolean hasDoctor;
    private String shipType;

    public Sloop(String name, String captain, int battleSkill, int commissionFee, boolean hasDoctor) {
        super(name, captain, battleSkill);
        this.commissionFee = commissionFee;
        this.hasDoctor = hasDoctor;
        shipType = "Sloop";
    } 
    
    public int getCommissionFee() {
        return commissionFee;
    }   

    public boolean hasDoctor() {
        return hasDoctor;
    }

    public void setCommissionFee(int commissionFee) {
        this.commissionFee = commissionFee;
    }

    @Override
    public boolean canFightEncounter(EncounterType encounter) {
        if(encounter == EncounterType.BLOCKADE){
            return false;
        }
        else{
            return true;
        }
    }
    
    @Override
    public String toString() {
        return "\nShip:" + name +
               ", Ship Type:" + shipType +
               ", Captain:" + captain + 
               ", Battle Skill:" + battleSkill + 
               ", Has Doctor:" + hasDoctor + 
               ", State:" + shipState + 
               ", Commission Fee:" + commissionFee;
    }
}
