package battleRoyal;

public class RobotEasy extends Character{
    public static final String name = "Robot(Easy)";
    public static final DefWeapon myWeapon = new DefWeapon(0.8);
    
    public RobotEasy(){
        super(name, myWeapon);
    }
    @Override
    public String toString() {
        return "ROBOT: " +super.toString();
    }
}
