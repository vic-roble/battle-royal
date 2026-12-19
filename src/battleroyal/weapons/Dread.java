package battleroyal.weapons;
import battleroyal.characters.Character;

public class Dread extends Weapon{
    public static final String name = "Dread";

    public Dread(){
        super(name, 0.5, "atk+20, hp-10, stm-2");
    }

    public void applyBuff(Character character){

        character.incAtk(20);
        character.decHp(10);
        character.decStm(2);
    } 

    @Override
    public String describe() {
        return "--- [ESCOPETA (DREAD)] ---" + "Una escopeta pesada diseñada para ofrecer una gran potencia en distancias cortas."
         +"Su peso y retroceso dificultan los movimientos prolongados " ;
    }
}
