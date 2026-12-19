package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public class Gonzy extends Tank{
//VARS
    public static final String name = "Gonzy";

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
        //ENERGY VAMPIRE, PRO: +1stm, -1stm enemy
        super.ult(other);
        other.decStm();; 
        this.incStm(3);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + "+3stm " + other. getName() + "-1stm");
            writer.write(this.getName() + "+3stm " + other. getName() + "-1stm");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }
}
