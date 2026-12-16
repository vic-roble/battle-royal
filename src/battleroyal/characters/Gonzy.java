package battleroyal.characters;
import battleroyal.weapons.*;

public class Gonzy extends Tank{
//VARS
    public static final String name = "Gonzy";

//CONS
    public Gonzy(Weapon weapon){
        super(name, weapon);
    }
    public Gonzy(Integer hp, Weapon weapon){
        super(name, hp, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //ENERGY VAMPIRE, PRO: +1stm, -1stm enemy
        super.ult(other);
        other.decStm();; 
        this.incStm();
    }
}
