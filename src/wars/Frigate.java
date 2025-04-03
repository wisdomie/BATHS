package wars;

public class Frigate extends Ship {
    private int cannons;
    private boolean hasPinnace; 

    public Frigate(String name, int cannons, boolean hasPinnace, String captain, int battleSkill) {
        super(name, captain, battleSkill);
        this.cannons = cannons;
        this.hasPinnace = hasPinnace;
    }

    public int getCannons() {
        return cannons;
    }

    public boolean hasPinnace() {
        return hasPinnace;
    }

    public void setCannons(int cannons) {
        this.cannons = cannons;
    }

    @Override
    public String toString() {
        return "Frigate{" +
                "name='" + getName() + '\'' +
                ", cannons=" + cannons +
                ", hasPinnace=" + hasPinnace +
                ", captain='" + getCaptain() + '\'' +
                ", battleSkill=" + getBattleSkill() +
                '}';
    }
        
}
