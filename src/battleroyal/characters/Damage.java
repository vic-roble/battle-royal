package battleroyal.characters;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import battleroyal.weapons.*;

public abstract class Damage extends Character{
//VARS
    public static final Integer ATK_DEF_DMG = 30;

//CONS
    public Damage(String name, Weapon weapon){
        this(name, ATK_DEF_DMG, weapon);
    }
    public Damage(String name, Integer atk, Weapon weapon){
        super(name, HP_DEF, atk, STM_DEF, weapon);
    }

//METHODS
    @Override
    public String toString() {
        return "DAMAGE: " + super.toString();
    }
    @Override
    public void skill() {
        super.skill();
        incAtk(5);
        decHp(5);

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            System.out.println(this.getName() + " +5 atk, -5hp");
            writer.write(this.getName() + "+5 atk, -5hp");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }
}
