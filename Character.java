package battleRoyal;
//import java.util.concurrent.ThreadLocalRandom;

import javax.swing.Action;

import battleRoyal.Game.CharacterE;

public abstract class Character implements Actions{
//VARS
    private String name;
    private Integer hp; //ALWAYS BIGGER THAN 0
    private Integer atk;
    private Integer stm;
    private Weapon weapon;
    public static final Integer HP_DEF = 100;
    public static final Integer ATK_DEF = 15;
    public static final Integer STM_DEF = 1;

    public enum  ActionE{
        NORMALATK, SKILL, ULT //enum abilities
    }

//CONS
    public Character(String name, Weapon weapon){
        this(name, HP_DEF, ATK_DEF, STM_DEF, weapon);
    }

    public Character(String name, Integer hp, Integer atk, Integer stm, Weapon weapon){
        this.name = name;
        this.hp = hp;
        this.atk = atk;
        this.stm = stm;
        this.weapon = weapon;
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

//METHODS
    public void turn(Character other){
        System.out.println("Elige accion.");
        ActionE myAction = null;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Choose an action: " + this.describe(););
                String input = sc.nextLine().toUpperCase();

                myCharacter = CharacterE.valueOf(input);
                if (myBooleans[myCharacter.getId()] == false) {
                    throw new Exception("That character has already been choosen.");
                }
                valid = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Character! Try again.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        Weapon myWeapon = ChooseWeapon(sc);

        switch (myCharacter) {
            case EVA:
                myBooleans[0] = false;
                return new Eva(myWeapon);
            case ELISEO:
                myBooleans[1] = false;
                return new Eliseo(myWeapon);
            case KARLA:
                myBooleans[2] = false;
                return new Karla(myWeapon);
        }
    }



    public void normalAtk(Character other) {
        this.decStm();
        if (ThreadLocalRandom.current().nextDouble() < this.weapon.getAccuracy()) {
            Integer dmg = this.getAtk();
            other.decHp(dmg);
        } else {
            System.out.println("You have missed!");
        }
    }
    @Override
    public void skill(Character other) {
        this.decStm();
        //System.err.println("SKILL UNDEFINED"); 
    }
    @Override
    public void ult(Character other) {
        this.decStm();
        this.decStm();
        //System.err.println("ULT UNDEFINED"); 
    }
    @Override
    public void applyWeaponBuff() {
        this.weapon.applyBuff(this);
    }
    @Override
    public String describe() {
        return "DESCRIBE UNDEFINED"; 
    }
    @Override
    public String takesDmg() {
        System.out.println("ouch");
    }
    @Override
    public String dies() {
        System.out.println("im dead :("); 
        setHp(0); //CHECK      
    }
    @Override
    public String wins() {
        System.out.println("YIPPY");
    }
}
