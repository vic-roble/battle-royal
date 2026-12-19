package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;


public abstract class Support extends Character{
//VARS
    public static final Integer STM_DEF_SPP = 3;

//CONS
    public Support(String name, Weapon weapon){
        this(name, STM_DEF_SPP, weapon);
    }
    public Support(String name, Integer stm, Weapon weapon){
        super(name, HP_DEF, ATK_DEF, stm, weapon);
    }
    
//METHODS
    @Override
    public String toString() {
        return "SUPPORT: " + super.toString();
    }

    @Override
    public void skill() {
        // TODO Auto-generated method stub
        super.skill();
        this.incAtk(10);
        this.decHp(5);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + " +10 atk, -5hp");
            writer.write(this.getName() + "+10 atk, -5hp");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }
}
