package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public class Karla extends Damage{
//VARS
    public static final String name =  "KARLA";

//CONS
    public Karla(Weapon weapon){
        super(name, weapon);
    }
    public Karla(Integer atk, Weapon weapon){
        super(name, atk, weapon);
    }

//METHODS
    @Override
    public void ult(Character other) {
        //KAMEHAMEHA, PRO: 0.5hp enemy CONS: -15atk
        super.ult(other);
        Integer oghp = other.getHp();
        other.setHp(oghp / 2);
        this.decHp(15);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + "-15atk " + other. getName() + "hpx0.5");
            writer.write(this.getName() + "-15atk " + other. getName() + "hpx0.5");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }

    @Override
    public String describe() {
        // TODO Auto-generated method stub
        return "[normalatk]=stm-1, atk-"+this.getAtk()+"accuracy:"+ this.getWeapon().getAccuracy() + "--- \n[skill]= stm-2, atk+5, hp-5 --- \n[ult]= stm-5, atk-15, -hp*0.5 enemy--- [skip]= save stm";
    }
}
