package battleroyal.actions;

import battleroyal.characters.Character;
import java.util.Scanner;

public interface Actions {
    public void action(Character other, Scanner sc);
    public void normalAtk(Character other); //-1stm
    public void skill(Character other); //-1stm
    public void ult(Character other); //-2stm
    public void applyWeaponBuff();
    public String describe();
    public String takesDmg();
    public String dies();
    public String wins();
} 
