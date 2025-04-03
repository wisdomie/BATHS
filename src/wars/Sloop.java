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
    final private boolean hasDoctor;
    
    public Sloop(String name, boolean hasDoctor, String captain, int battleSkill) {
        super(name, captain, battleSkill);
        
        this.hasDoctor = hasDoctor;
    } 
    
    public boolean hasDoctor() {
        return hasDoctor;
    }

    @Override
    public boolean canFightEncounter(EncounterType encounter) {
        return !(encounter == EncounterType.BLOCKADE && !hasDoctor);
    }
    
    @Override
    public String toString() {
        return "Sloop{" +
                "name='" + getName() + '\'' +
                ", hasDoctor=" + hasDoctor +
                ", captain='" + getCaptain() + '\'' +
                ", battleSkill=" + getBattleSkill() +
                '}';
    }
}
