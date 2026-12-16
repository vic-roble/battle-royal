package battleroyal.characters;
import battleroyal.weapons.*;


public abstract class Support extends Character{
//VARS
    public static final Integer STM_DEF_SPP = 3;

//CONS
    public Support(String name, Weapon weapon){
        this(name, STM_DEF_SPP, weapon);
    }
    public Support(String name, Integer stm, Weapon weapon){
        super(name, HP_DEF, ATK_DEF, stm, weapon);
    }
    
//METHODS
    @Override
    public String toString() {
        return "SUPPORT: " + super.toString();
    }
}
