/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;

/**
 * A specialized ship class representing a Sloop in the project.
 * Sloops are smaller ships that cannot fight blockades but are versatile for other encounters.
 * @author dylanbates
 */
public class Sloop extends Ship{
    /** Whether the ship has a doctor onboard */
    private boolean hasDoctor;
    /** The type of ship (always "Sloop") */
    private String shipType;

    /**
     * Creates a new Sloop with specified attributes.
     * @param name Ship's name
     * @param captain Captain's name
     * @param battleSkill Battle skill rating
     * @param commissionFee Fee for commissioning the ship
     * @param hasDoctor Whether the ship has a doctor onboard
     */
    public Sloop(String name, String captain, int battleSkill, int commissionFee, boolean hasDoctor) {
        super(name, captain, battleSkill);
        this.commissionFee = commissionFee;
        this.hasDoctor = hasDoctor;
        shipType = "Sloop";
    } 
    
    public int getCommissionFee() {
        return commissionFee;
    }   

    /**
     * @return Whether the ship has a doctor onboard
     */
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
