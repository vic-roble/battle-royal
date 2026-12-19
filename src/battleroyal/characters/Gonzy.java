package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public class Gonzy extends Tank{
//VARS
    public static final String name = "GONZY";

//CONS
    public Gonzy(Weapon weapon){
        super(name, weapon);
    }
    public Gonzy(Integer hp, Weapon weapon){
        super(name, hp, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //ENERGY VAMPIRE, PRO: +3stm, -22stm enemy
        super.ult(other);
        other.decStm(2);
        this.incStm(3);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + "+3stm " + other. getName() + "-2stm");
            writer.write(this.getName() + "+3stm " + other. getName() + "-2stm");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }

    @Override
    public String describe() {
        // TODO Auto-generated method stub
        return "[normalatk]=stm-1, atk-"+this.getAtk()+"accuracy:"+ this.getWeapon().getAccuracy() + "--- \n[skill]= stm-2, atk+15, hp-10 --- \n[ult]= stm-5, stm+3, stm-2 enemy --- [skip]= save stm";
    }
}
