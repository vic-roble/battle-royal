package battleroyal.characters;
import battleroyal.weapons.*;

public class Galilea extends Tank{
//VARS
    public static final String name = "Galilea";

//CONS
    public Galilea(Weapon weapon){
        super(name, weapon);
    }
    public Galilea(Integer hp, Weapon weapon){
        super(name, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //THE WEAKEN, PRO: -10atk enemy CONS: 0.75hp
        super.ult(other);
        other.decAtk(10);
        Integer newhp = (this.getHp() * 3/4); 
        this.setHp(newhp);
    }
}