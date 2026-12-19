package battleroyal.weapons;
import battleroyal.characters.Character;

public class Dbsword extends Weapon{
    public static final String name = "DemonbloodSword";

    public Dbsword(){
        super(name, 0.8, "atk+5, hp+5");
    }

    public void applyBuff(Character character){

        character.incAtk(5);
        character.incHp(5);
    } 

    @Override
    public String describe() {
        return "--- [(DEMONOBLOOD) SWORD] ---"
            + "Una antigua katana cuya hoja brilla con un resplandor rojizo" + 
            " Se dice que absorbe la energía vital de su portador para aumentar su poder" +
             "Es ligera, rápida y peligrosa, pero exige asumir ciertos riesgos. ";
    }

}
