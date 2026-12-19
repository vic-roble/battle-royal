package battleroyal.weapons;
import battleroyal.characters.Character;

public class Eclipse extends Weapon{
    public static final String name = "Eclipse";

    public Eclipse(){
        super(name, 0.7, "atk+10, stm+1");
    }

    public void applyBuff(Character character){

        character.incAtk(10);
        character.incStm(1);
    } 

    @Override
    public String describe() {
        return "--- [LIBRO HECHIZOS (ECLIPSE)] ---" 
        + "Un libro de hechizos prohibidos que contiene conocimientos sobre magia defensiva y protección"
         + "Es ideal para quienes prefieren resistir los ataques y controlar el combate." ;
    }
}
