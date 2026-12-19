package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public class Eliseo extends Support{
//VARS
    public static final String name = "ELISEO";

//CONS
    public Eliseo(Weapon weapon){
        super(name, weapon);
    }
    public Eliseo(Integer stm, Weapon weapon){
        super(name, stm, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //RESURRECT, PRO: ogHp CONS: -5atk
        super.ult(other);
        this.setHp(HP_DEF);
        this.decAtk(5);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + " ogHp, -5atk ");
            writer.write(this.getName() + " ogHp, -5atk ");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }

    }


    @Override
    public String describe() {
        // TODO Auto-generated method stub
<<<<<<< HEAD
        return "[normalatk]=stm-1, atk-"+this.getAtk()+"accuracy:"+ this.getWeapon().getAccuracy() + "--- [skill]= stm-2, atk+10, hp-5 --- [ult]= stm-5, atk-5, hp=100 --- [skip]= save stm";
=======
        return "[normalatk]=stm-1, atk-"+this.getAtk()+"accuracy:"+ this.getWeapon().getAccuracy() + "--- \n[skill]= stm-2, atk+10, hp-5 --- \n[ult]= stm-5, atk-5, hp=100 --- \n[skip]= save stm";
>>>>>>> 1e3dc466265b8e753b5e79763135c743e3d2fbdb
        }
}
