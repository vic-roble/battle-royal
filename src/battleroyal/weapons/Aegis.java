package battleroyal.weapons;
import battleroyal.characters.Character;

public class Aegis extends Weapon{
    public static final String name = "Aegis";

    public Aegis(){
        super(name, 0.6, "atk-10, hp+35");
    }

    public void applyBuff(Character character){

        character.decAtk(10);
        character.incHp(35);
        character.decAtk(-10);
    } 

    @Override
    public String describe() {
        return "--- [ESCUDO (AEGIS)]---" 
        + "Escudo capaz de generar una barrera de energía alrededor de su portador." 
        + "Sacrifica capacidad ofensiva para proporcionar una mayor protección. " ;
    }
}
