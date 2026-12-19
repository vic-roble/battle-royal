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
        //BURST, PRO: -60hp enemy CONS: -2 stm
        super.ult(other);
        other.decHp(60);
        this.decStm(2);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + "-2stm " + other. getName() + "-60hp");
            writer.write(this.getName() + "-2stm " + other. getName() + "-60hp");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }
}
