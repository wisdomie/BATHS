/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package wars;
import java.io.Serializable;
/**
 *
 * @author wi23aac
 */
public abstract class Ship implements Serializable{
    protected String name;
    protected String captain;
    protected int battleSkill;
    protected int commissionFee;
    protected ShipState shipState;
   
    
    public Ship (String name, String captain, int battleSkill) {
        this.name = name;
        this.captain = captain;
        this.battleSkill = battleSkill;
        this.commissionFee = 0;
        this.shipState = ShipState.RESERVE;
    }
    
    public String getName() {
        return name;
    }
    
    public String getCaptain(){
        return captain;
    }
    
    public int getBattleSkill() {
        return battleSkill;
    }
    
    public int getCommissionFee() {
        return commissionFee;
    }
    
    public void setCommissionFee(int fee){
        commissionFee = fee;
    }
    
    public ShipState getShipState(){
        return shipState;
    }

    public void setShipState(ShipState state){
        shipState = state;
    }
    
    public abstract boolean canFightEncounter(EncounterType encounter);
    public abstract String toString();
}
