package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public class Kaue extends Damage{
//VARS
    public static final String name =  "Kaue";

//CONS
    public Kaue(Weapon weapon){
        super(name, weapon);
    }
    public Kaue(Integer atk, Weapon weapon){
        super(name, atk, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //BURST, PRO: -60hp enemy CONS: -10 atk
        super.ult(other);
        other.decHp(60);
        this.decAtk(10);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + "-10atk " + other. getName() + "-60hp");
            writer.write(this.getName() + "-10atk " + other. getName() + "-60hp");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }

    @Override
    public String describe() {
        // TODO Auto-generated method stub
        return "[normalatk]=stm-1, atk-"+this.getAtk()+"accuracy:"+ this.getWeapon().getAccuracy() + "--- \n[skill]= stm-2, atk+5, hp-5 --- \n[ult]= stm-5, atk-10, hp-60 enemy--- [skip]= save stm";
    }
}
