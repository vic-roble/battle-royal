package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public class Eliseo extends Support{
//VARS
    public static final String name = "Eliseo";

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
        //RESURRECT, PRO: ogHp CONS: -5atk, +1stm enemy
        super.ult(other);
        this.setHp(HP_DEF);
        this.decAtk(5);
        other.incStm();

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + " ogHp, -5atk " + other.getName() + " +1stm");
            writer.write(this.getName() + " ogHp, -5atk " + other.getName() + " +1stm");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }
}
