package battleroyal.characters;
import battleroyal.weapons.*;

public class Kaue extends Damage{
//VARS
    public static final String name =  "Kaue";

//CONS
    public Kaue(Weapon weapon){
        super(name, weapon);
    }
    public Kaue(Integer atk, Weapon weapon){
        super(name, atk, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //BURST, PRO: -60hp enemy CONS: -2 stm
        super.ult(other);
        other.decHp(60);
        this.decStm(2);
    }
}
