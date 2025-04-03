/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wars;

/**
 *
 * @author dylanbates
 */
abstract class Sloop extends Ship{
    private boolean hasDoctor;
    
    public Sloop(String name, boolean hasDoctor, String captain, int battleSkill) {
        super(name, captain, battleSkill);
        
        this.hasDoctor = hasDoctor;
    } 
    
    public boolean hasDoctor() {
        return hasDoctor;
    }
    
    @Override
    public String toString() {
        return "Ship: " + name + 
               "\nCaptain: " + captain + 
               "\nBattle Skill: " + battleSkill +
               "\nHas a Doctor: " + hasDoctor +
               "\nState: " + shipState;
    }
}
