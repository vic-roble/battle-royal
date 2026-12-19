package battleroyal.weapons;
import battleroyal.characters.Character;

public class Kryon extends Weapon{
    public static final String name = "Kryon";

    public Kryon(){
        super(name, 0.8, "atk+7, hp+5");
    }

    public void applyBuff(Character character){
        character.incAtk(7);
        character.incHp(5);
    } 

    @Override
    public String describe() {
        return "--- [PISTOLA (KRYON)] ---" +
         "Una pistola experimental que utiliza impulsos eléctricos para neutralizar a sus enemigos" +
         "Es ligera y consume poca energía física. ";
    }
}
