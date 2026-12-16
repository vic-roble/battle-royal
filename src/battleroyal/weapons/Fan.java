package battleroyal.weapons;
import battleroyal.characters.Character;

public class Fan extends Weapon{
    public static final String name = "Fan";

    public Fan(){
        super(name, 0.85, "atk-5, hp+10");
    }

    public void applyBuff(Character character){
        character.decAtk(5);
        character.incHp(10);
    } 
    
}
