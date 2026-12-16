package battleroyal.characters;
import battleroyal.weapons.*;

public class Eliseo extends Support{
//VARS
    public static final String name = "Eliseo";

//CONS
    public Eliseo(Weapon weapon){
        super(name, weapon);
    }
    public Eliseo(Integer stm, Weapon weapon){
        super(name, stm, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //RESURRECT, PRO: ogHp CONS: -5atk, +1stm enemy 
        super.ult(other);
        this.setHp(HP_DEF);
        this.decAtk(5);
        other.incStm();
    }
}
