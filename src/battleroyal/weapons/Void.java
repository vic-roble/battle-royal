package battleroyal.weapons;
import battleroyal.characters.Character;

public class Void extends Weapon{
    public static final String name = "Void";

    public Void(){
        super(name, 1.0, "atk+5, hp+3");
    }

    public void applyBuff(Character character){

        character.incAtk(5);
        character.incHp(3);
    } 

    @Override
    public String describe() {
        return "---- Báculo Void ---" + "Un báculo que contiene una pequeña dimensión oscura en su interior" + 
        "Permite canalizar energía del vacío y debilitar poco a poco a los rivales. ";
    }
}
