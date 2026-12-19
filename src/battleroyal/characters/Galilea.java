package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public class Galilea extends Tank{
//VARS
    public static final String name = "GALILEA";

//CONS
    public Galilea(Weapon weapon){
        super(name, weapon);
    }
    public Galilea(Integer hp, Weapon weapon){
        super(name, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //THE WEAKEN, PRO: -10atk enemy CONS: 0.75hp
        super.ult(other);
        other.decAtk(10);
        Integer newhp = (this.getHp() * 3/4); 
        this.setHp(newhp);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + "hpx0.75 " + other. getName() + "-10atk");
            writer.write(this.getName() + "hpx0.75 " + other. getName() + "-10atk");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }

    @Override
    public String describe() {
        // TODO Auto-generated method stub
        return "[normalatk]=stm-1, atk-"+this.getAtk()+"accuracy:"+ this.getWeapon().getAccuracy() + "--- \n[skill]= stm-2, atk+15, hp-10 --- \n[ult]= stm-5, atk-10 enemy, hp*0.75 --- \n[skip]= save stm";
    }

}