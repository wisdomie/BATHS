/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;

/**
 * A specialized ship class representing a Frigate in the project.
 * Frigates are medium-sized warships that can carry cannons and may have a pinnace.
 * Their commission fee is calculated based on the number of cannons.
 * @author Shrey Patel
 */
class Frigate extends Ship {
    /** The number of cannons the frigate carries */
    private int cannons;
    /** Whether the frigate has a pinnace (small boat) */
    private boolean hasPinnace; 
    /** The type of ship (always "Frigate") */
    private String shipType;

    /**
     * Creates a new Frigate with specified attributes.
     * @param name Ship's name
     * @param captain Captain's name
     * @param battleSkill Battle skill rating
     * @param cannons Number of cannons the frigate carries
     * @param hasPinnace Whether the frigate has a pinnace
     */
    public Frigate(String name, String captain, int battleSkill, int cannons, boolean hasPinnace) {
        super(name, captain, battleSkill);
        this.cannons = cannons;
        this.hasPinnace = hasPinnace;
        shipType = "Frigate";
        calculateCommissionFee();
    }

    /**
     * @return The number of cannons the frigate carries
     */
    public int getCannons() {
        return cannons;
    }

    /**
     * @return Whether the frigate has a pinnace
     */
    public boolean hasPinnace() {
        return hasPinnace;
    }

    /**
     * Sets the number of cannons for the frigate.
     * @param cannons The new number of cannons
     */
    public void setCannons(int cannons) {
        this.cannons = cannons;
    }
    

    /**
     * Calculates the commission fee based on the number of cannons.
     * The fee is set to 10 times the number of cannons.
     */
    public void calculateCommissionFee() {
        setCommissionFee(cannons * 10);
    }

    @Override
    public boolean canFightEncounter(EncounterType encounter) {
        if(encounter == EncounterType.BLOCKADE && !hasPinnace){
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
               ", Cannons:" + cannons + 
               ", Has Pinnace:" + hasPinnace + 
               ", State:" + shipState + 
               ", Commission Fee:" + commissionFee;
    }
        
}
