package battleroyal.characters;
import battleroyal.weapons.*;

public abstract class Damage extends Character{
//VARS
    public static final Integer ATK_DEF_DMG = 30;

//CONS
    public Damage(String name, Weapon weapon){
        this(name, ATK_DEF_DMG, weapon);
    }
    public Damage(String name, Integer atk, Weapon weapon){
        super(name, HP_DEF, atk, STM_DEF, weapon);
    }

//METHODS
    @Override
    public String toString() {
        return "DAMAGE: " + super.toString();
    }
    @Override
    public void skill() {
        super.skill();
        incAtk(5);
        decHp(5);
    }
}
