package battleRoyal;

public class Dsword extends Weapon{
    public static final String name = "Demon Blood Sword";

    public Dsword(){
        super(name, 0.7, "atk+10");
    }

    public void applyBuff(Character character){

        character.incAtk(10);
    } 
}
