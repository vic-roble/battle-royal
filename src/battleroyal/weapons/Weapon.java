package battleroyal.weapons;
import battleroyal.characters.Character;

public abstract class Weapon {
//VARS
    private String name;
    private Double accuracy;
    private String buff;

//CONS
    public Weapon(String name, Double accuracy) {
        this(name, accuracy, "");
    }
    public Weapon(String name, Double accuracy, String buff) {
        this.name = name;
        this.accuracy = accuracy;
        this.buff = buff;
    }

//GET & SET
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Double getAccuracy() {
        return accuracy;
    }
    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
    }
    public String getBuff() {
        return buff;
    }

//METHODS
    @Override
    public String toString() {
        return "WEAPON[name="+getName()+", accuracy="+getAccuracy()+", buff="+getBuff()+"]";
    }

    public void applyBuff(Character character){
        
    }

    public abstract String describe();
}
