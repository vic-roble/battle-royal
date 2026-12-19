package battleroyal.weapons;
import battleroyal.characters.Character;

public class Chimera extends Weapon{
    public static final String name = "Chimera";

    public Chimera(){
        super(name, 0.8, "atk+5, stm+2");
    }

    public void applyBuff(Character character){

        character.incAtk(5);
        character.incStm(2);
    } 

    @Override
    public String describe() {
        return "--- [ESCOPETA (CHIMERA)] ---" + "Un arma tecnológica diseñada para ofrecer un rendimiento equilibrado." 
        +  "No destaca especialmente en ninguna estadística, pero tampoco presenta grandes debilidades. " ;
    }
}
