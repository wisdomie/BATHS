/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package wars;
import java.io.Serializable;
/**
 * Abstract base class representing a ship in project.
 * Provides common functionality and attributes for all ship types.
 * @author wi23aac
 */
public abstract class Ship implements Serializable{
    /** The name of the ship */
    protected String name;
    /** The name of the ship's captain */
    protected String captain;
    /** The ship's battle skill rating */
    protected int battleSkill;
    /** The fee required to commission the ship */
    protected int commissionFee;
    /** The current operational state of the ship */
    protected ShipState shipState;
   
    
    /**
     * Creates a new ship with basic attributes.
     * @param name The ship's name
     * @param captain The captain's name
     * @param battleSkill The ship's battle skill rating
     */
    public Ship (String name, String captain, int battleSkill) {
        this.name = name;
        this.captain = captain;
        this.battleSkill = battleSkill;
        this.commissionFee = 0;
        this.shipState = ShipState.RESERVE;
    }
    
    /**
     * @return The name of the ship
     */
    public String getName() {
        return name;
    }
    
    /**
     * @return The name of the ship's captain
     */
    public String getCaptain(){
        return captain;
    }
    
    /**
     * @return The ship's battle skill rating
     */
    public int getBattleSkill() {
        return battleSkill;
    }
    
    /**
     * @return The commission fee for the ship
     */
    public int getCommissionFee() {
        return commissionFee;
    }
    
    /**
     * Sets the commission fee for the ship.
     * @param fee The new commission fee
     */
    public void setCommissionFee(int fee){
        commissionFee = fee;
    }
    
    /**
     * @return The current operational state of the ship
     */
    public ShipState getShipState(){
        return shipState;
    }

    /**
     * Sets the state of the ship.
     * @param state The new state of the ship
     */
    public void setShipState(ShipState state){
        shipState = state;
    }
    
    /**
     * Determines if this ship can fight a specific type of encounter.
     * Must be implemented by concrete ship classes.
     * @param encounter The type of encounter to check
     * @return true if the ship can fight the encounter, false otherwise
     */
    public abstract boolean canFightEncounter(EncounterType encounter);

    /**
     * Returns a string representation of the ship's attributes.
     * Must be implemented by concrete ship classes.
     * @return A string containing the ship's details
     */
    public abstract String toString();
}
