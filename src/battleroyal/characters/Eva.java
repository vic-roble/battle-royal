package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public class Eva extends Support{
//VARS
    public static final String name = "Eva";

//CONS
    public Eva(Weapon weapon){
        super(name, weapon);
    }
    public Eva(Integer stm, Weapon weapon){
        super(name, stm, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //COMMUNITY DOC, PRO: +40hp CONS: +10hp enemy 
        super.ult(other);
        other.incHp(10);
        this.incHp(40);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + "+40hp " + other. getName() + "+10hp");
            writer.write(this.getName() + "+40hp " + other. getName() + "+10hp");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }

    @Override
    public String describe() {
        // TODO Auto-generated method stub
        return "[normalatk]=stm-1, atk-"+this.getAtk()+"accuracy:"+ this.getWeapon().getAccuracy() + "--- \n[skill]= stm-2, atk+10, hp-5 --- \n[ult]= stm-5, hp+20, hp+10 enemy --- \n[skip]= save stm";
    }
}
