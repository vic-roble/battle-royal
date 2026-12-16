package battleroyal.characters;
import battleroyal.weapons.*;

public class RobotHard extends Character{
    //public static final String name = "Robot(Hard)";
    public static final DefWeapon myWeapon = new DefWeapon(1.0);
    public static final Integer HP_DEF_HARD = 150;
    public static final Integer ATK_DEF_HARD = 20;


    public RobotHard(String name){
        super(name, HP_DEF_HARD, ATK_DEF_HARD, 1, myWeapon);
    }

    @Override
    public String toString() {
        return "ROBOT: " +super.toString();
    }
}
