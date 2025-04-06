/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;

import java.io.Serializable;

/**
 * This class represents an encounter in the game.
 * It contains information about the encounter number, type, location, battle skill, and prize.
 * @author ShreyPatel
 */
public class Encounter implements Serializable {
    private int encounterNo;
    private EncounterType encounterType;
    private String loc;
    private int battleSkill;
    private int prize;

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
    
    public String toString(){
        return "Encounter: " + encounterNo + 
        "\nType: " + encounterType + 
        "\nLocation: " + loc + 
        "\nBattle Skill: " + battleSkill + 
        "\nPrize: " + prize;
    }
}
