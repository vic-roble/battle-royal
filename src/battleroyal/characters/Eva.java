package battleroyal.characters;
import battleroyal.weapons.*;

public class Eva extends Support{
//VARS
    public static final String name = "Eva";

//CONS
    public Eva(Weapon weapon){
        super(name, weapon);
    }
    public Eva(Integer stm, Weapon weapon){
        super(name, stm, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //COMMUNITY DOC, PRO: +40hp CONS: +20hp enemy 
        super.ult(other);
        other.incHp(20);
        this.incHp(40);
    }
}
