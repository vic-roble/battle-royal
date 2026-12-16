package battleroyal.characters;
import battleroyal.weapons.*;


public class RobotEasy extends Character{
    //public static final String name = "Robot(Easy)";
    public static final DefWeapon myWeapon = new DefWeapon(0.8);
    
    public RobotEasy(String name){
        super(name, 5, myWeapon); //HP FOR TEST
    }
    
    @Override
    public String toString() {
        return "ROBOT: " +super.toString();
    }
}
