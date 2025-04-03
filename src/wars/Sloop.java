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
    
    public Sloop(String name, String captain, int battleSkill, int commissionFee, boolean hasDoctor) {
        super(name, captain, battleSkill);
        this.commissionFee = commissionFee;
        this.hasDoctor = hasDoctor;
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
    public String canFightEncounter(EncounterType encounter) {
        if(encounter == EncounterType.BLOCKADE){
            return "Sloop " + name + " cant fight in a blockade";
        }
        else{
            return "Sloop " + name + " can fight in encounter";
        }
    }
    
    @Override
    public String toString() {
        return "Ship: " + name + 
               "\nCaptain: " + captain + 
               "\nBattle Skill: " + battleSkill + 
               "\nHas Doctor: " + hasDoctor + 
               "\nState: " + shipState + 
               "\nCommission Fee: " + commissionFee;
    }
}
