package battleroyal.weapons;
import battleroyal.characters.Character;

public class TH extends Weapon{
    public static final String name = "Titan Hammer";

    public TH(){
        super(name, 0.6, "atk+15, hp-5");
    }

    public void applyBuff(Character character){

        character.incAtk(15);
        character.decHp(5);
        
    } 
    @Override
    public String describe() {
        return "--- [(TITAN) HAMMER] ---" + 
        "Un enorme martillo fabricado con materiales extremadamente resistentes."+
        " Su peso proporciona una gran sensación de seguridad y potencia, aunque limita la agilidad de quien lo utiliza.";
    }

}
