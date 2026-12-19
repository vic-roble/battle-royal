package battleroyal.weapons;
import battleroyal.characters.Character;

public class Frostbite extends Weapon{
    public static final String name = "Frostbite";

    public Frostbite(){
        super(name, 0.6, "atk+10, hp+5, stm-1");
    }

    public void applyBuff(Character character){

        character.incAtk(10);
        character.incHp(5);
        character.decStm(1);
    } 

    @Override
    public String describe() {
        return "--- [VARA (FROSTBITE)] ---" + "Una vara creada a partir de cristales de hielo eterno" 
        + "Su energía permite ralentizar a los rivales y mantener el control del combate" ;
    }
}
