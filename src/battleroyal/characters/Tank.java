package battleroyal.characters;
import battleroyal.weapons.*;


public abstract class Tank extends Character {
//VARS
    public static final Integer HP_DEF_TNK = 150;

//CONS
    public Tank(String name, Weapon weapon){
        this(name, HP_DEF_TNK, weapon);
    }
    public Tank(String name, Integer hp, Weapon weapon){
        super(name, hp, ATK_DEF, STM_DEF, weapon);
    } 

//METHODS
    @Override
    public String toString() {
        return "TANK: " + super.toString();
    }

    @Override
    public void skill() {
        // TODO Auto-generated method stub
        super.skill();
        incAtk(15);
        decHp(10);
    }
}
