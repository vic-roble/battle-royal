package battleroyal.weapons;
import battleroyal.characters.Character;

public class Loki extends Weapon{
    public static final String name = "Loki";

    public Loki(){
        super(name, 0.7, "atk+10, hp+3");
    }

    public void applyBuff(Character character){

        character.incAtk(10);
        character.incHp(3);
    } 

    @Override
    public String describe() {
        return "--- [DAGAS DE (LOKI)] ---" + 
        "Dos dagas casi invisibles que parecen desaparecer entre las sombras" + 
        "Están diseñadas para personajes ágiles que prefieren la velocidad y la movilidad antes que la resistencia.";
    }
}
