package battleRoyal;

public interface Actions {
    public void normalAtk(Character other); //-1stm
    public void skill(Character other); //-1stm
    public void ult(Character other); //-2stm
    public void applyWeaponBuff();
    public String describe();
    public String takesDmg();
    public String dies();
    public String wins();
} 
