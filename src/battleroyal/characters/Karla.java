package battleroyal.characters;
import battleroyal.weapons.*;

public class Karla extends Damage{
//VARS
    public static final String name =  "Karla";

//CONS
    public Karla(Weapon weapon){
        super(name, weapon);
    }
    public Karla(Integer atk, Weapon weapon){
        super(name, atk, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //KAMEHAMEHA, PRO: 0.5hp enemy CONS: -15atk
        super.ult(other);
        Integer oghp = other.getHp();
        other.setHp(oghp / 2);
        this.decHp(15);
    }
}
