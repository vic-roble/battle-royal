package battleroyal.weapons;

import battleroyal.characters.Character;

public class Toreto extends Weapon{
    public static final String name = "Toreto";

    public Toreto(){
        super(name, 0.30, "atk+20, hp+20");
    }

    public void applyBuff(Character character){
        character.incAtk(20);
        character.incHp(20);
    } 

    @Override
    public String describe() {
        return "--- [TORETO] ---" +
         "You don't turn your back on family " ;
    }

}

