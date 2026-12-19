package battleroyal.characters;

import battleroyal.actions.*;
import battleroyal.weapons.*;
import battleroyal.enums.*;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Character implements Actions{
//VARS
    private String name;
    private Integer hp; 
    private Integer atk;
    private Integer stm;
    private Weapon weapon;
    private Boolean isAlive;
    public static final Integer HP_DEF = 100;
    public static final Integer ATK_DEF = 15;
    public static final Integer STM_DEF = 1;

//CONS
    public Character(String name, Weapon weapon){
        this(name, HP_DEF, ATK_DEF, STM_DEF, weapon);
    }
    public Character(String name, Integer hp, Weapon weapon){
        this(name, hp, ATK_DEF, STM_DEF, weapon);
    }

    public Character(String name, Integer hp, Integer atk, Integer stm, Weapon weapon){
        this.name = name;
        this.hp = hp;
        this.atk = atk;
        this.stm = stm;
        this.weapon = weapon;
        this.isAlive = true;
    }

//GET & SET
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getHp() {
        return hp;
    }
    public void setHp(Integer hp) {
        this.hp = hp;
    }
    public Integer getAtk() {
        return atk;
    }
    public void setAtk(Integer atk) {
        this.atk = atk;
    }
    public Integer getStm() {
        return stm;
    }
    public void setStm(Integer stm) {
        this.stm = stm;
    }
    public Weapon getWeapon() {
        return weapon;
    }
    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }
    public Boolean getIsAlive() {
        return isAlive;
    }
    public void setIsAlive(Boolean isAlive) {
        this.isAlive = isAlive;
    }

    //INC/DEC atk, hp, stm
    public void incHp(Integer n){
        //Increment Hp
        this.setHp(this.getHp() + n);
    }
    public void decHp(Integer n){
        //Decrease Hp
        this.setHp(this.getHp() - n);
    }
    public void incAtk(Integer n){
        //Increment Atack
        this.setAtk(this.getAtk() + n);
    }
    public void decAtk(Integer n){
        //Decrease Atck
        this.setAtk(this.getAtk() - n);
    }
    public void incStm(){
        //Increment Stamina
        this.setStm(this.getStm() + STM_DEF);
    }
    public void decStm(){
        //Decrease Stamina
        this.setStm(this.getStm() - STM_DEF);
    }
    public void incStm(Integer n){
        //Increment Stamina
        this.setStm(this.getStm() + n);
    }
    public void decStm(Integer n){
        //Decrease Stamina
        this.setStm(this.getStm() - n);
    }
  

//METHODS @Override
    @Override
    public String toString() {
        return "CHARACTER[name="+getName()+", hp="+getHp()+", atk="+getAtk()+", stm="+getStm()+"]\n" + this.weapon.toString();
    }
    @Override
    public boolean equals(Object obj) {
        boolean same = false;
        if (obj instanceof Character) {
            Character otherCharacter = (Character) obj;
            same = this.getName().equals(otherCharacter.getName());
        }
        return same;
    }
    ////!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    public int compareTo(Character obj) {
        return this.hp.compareTo(obj.hp);
    }

//METHODS Actions
    @Override
    public final void action(Character other, Scanner sc){
        ActionType myAction = null;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("\n" + this.describe() + "Choose an action: ");
                String input = sc.nextLine().toUpperCase();

                myAction = ActionType.valueOf(input);
                if (this.getStm() < myAction.getStmCost()) {
                    throw new Exception("You do not have enough stamina to perform this action.");
                }
                valid = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid action! Try again.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        switch (myAction) {
            case SKIP:
                break;
            case NORMALATK:
                this.normalAtk(other);
                break;
            case SKILL:
                this.skill();
                break;
            case ULT:
                this.ult(other);
                break;
        }  

        System.out.println();
    }
    @Override
    public final void normalAtk(Character other) {
        this.decStm();
        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            if (ThreadLocalRandom.current().nextDouble() < this.weapon.getAccuracy()) {
                Integer dmg = this.getAtk();
                other.decHp(dmg);
                System.out.println(this.getName() + "->" + other.getName() + " -" + dmg + " hp.");
                writer.write(this.getName() + "->" + other.getName() + " -" + dmg + " hp.");
                writer.newLine();

                if(other.getHp() <= 0){
                    System.out.println(other.dies());
                }else{
                    System.out.println(other.takesDmg());
                }
            } else {
                System.out.println(this.getName() + "->You have missed!");
                writer.write(this.getName() + "->You have missed!");
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }
    @Override
    public void skill() {
        this.decStm(2);
    }
    @Override
    public void ult(Character other) {
        this.decStm(5);
    }
    @Override
    public final void applyWeaponBuff() {
        this.weapon.applyBuff(this);
    }
    @Override
    public String describe() {
        return "DESCRIBE UNDEFINED"; 
    }
    @Override
    public String takesDmg() {
        return this.getName() + ": ouch";   
    }
    @Override
    public String dies() {
        setHp(0); //CHECK 
        this.setIsAlive(false);
        return this.getName() + ": Im dead :(";  
    }
    @Override
    public String wins() {
        return this.getName() + ": YIPPY";
    }
}
