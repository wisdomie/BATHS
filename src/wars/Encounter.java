/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;


/**
 *
 * @author ShreyPatel
 */
public class Encounter {
    final private int encounterNo;
    final private EncounterType encounterType;
    final private String loc;
    final private int battleSkill;
    final private int prize;

    public Encounter(int encounterNo, EncounterType encounterType, String loc, int battleSkill, int prize) {
        this.encounterNo = encounterNo;
        this.encounterType = encounterType;
        this.loc = loc;
        this.battleSkill = battleSkill;
        this.prize = prize;
    }

    public int getEncounterNo() {
        return encounterNo;
    }

    public EncounterType getEncounterType() {
        return encounterType;
    }

    public String getLoc() {
        return loc;
    }

    public int getBattleSkill() {
        return battleSkill;
    }

    public int getPrize() {
        return prize;
    }
    
}
