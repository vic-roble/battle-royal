package battleRoyal;
import java.util.Arrays;
import java.util.Scanner;


public class Game {
    public final static Integer MAX_NO_PLAYERS = 6;
    public final static Integer MAX_NO_CHARACTERS = 6;
    private Integer round;
    private Integer noPlayers;
    private Character[] players;
    private Integer leftALive; //ADD THIS CHARACTERISTIC
    
    public enum DifficultyE{
        EASY, HARD//enum difficulty
    }
    public enum CharacterE{
        EVA(0), 
        ELISEO(1),
        KARLA(2), 
        KAUE(3), 
        GALILEA(4), 
        GONZY(5);//enum characters

        private final int id;

        CharacterE(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }
    }
    public enum  WeaponsE{
        DEMONSWORD, FAN, TORETO //enum weapons
    }
    public enum  AbilitiesE{//DELETE
        NORMALATK, SKILL, ULT //enum abilities
    }

    public Game(Integer noPlayers){
        this.round = 0;
        this.noPlayers = noPlayers;
        this.players = new Character[MAX_NO_PLAYERS];
    }
    
/////!!!!!!!!!!!!!!
    public Integer getRound() {
        return round;
    }
    public void setRound(Integer round) {
        this.round = round;
    }
    public Integer getNoPlayers() {
        return noPlayers;
    }
    public void setNoPlayers(Integer noPlayers) {
        this.noPlayers = noPlayers;
    }
    public Character[] getPlayers() {
        return players;
    }
    public void SetPlayer(int index, Character player) {
        this.players[index] = player;
    }

    static Game CreateGame(){//GOOD
        Scanner sc = new Scanner(System.in);

        int myNoPlayers = 0;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter number of players : ");
                myNoPlayers = sc.nextInt();
                sc.nextLine();

                if (myNoPlayers > MAX_NO_PLAYERS) {
                    throw new Exception("The number must be <=" + MAX_NO_PLAYERS);
                }
                if (myNoPlayers <= 0) {
                    throw new Exception("The number must be > 0");
                }

                valid = true;

            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Please enter an integer.");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        valid = false;
        DifficultyE myDifficulty = null;

        while (!valid) {
            try {
                System.out.print("Choose a difficulty: ");
                String input = sc.nextLine().toUpperCase();

                myDifficulty = DifficultyE.valueOf(input);
                valid = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Character! Try again.");
            }
        }

        Game myGame = new Game(myNoPlayers);
        myGame.InitializePlayers(myDifficulty, sc);

        sc.close();
        return myGame;
    }

    public void InitializePlayers(DifficultyE myDifficulty, Scanner sc){//GOOD
        Boolean[] myBooleans = new Boolean[MAX_NO_CHARACTERS];
        Arrays.fill(myBooleans, true);
        Character myCharacter = null;
        

        for(int i = 0; i < this.noPlayers; i++){
            myCharacter = ChooseCharacter(myBooleans, sc);
            myCharacter.applyWeaponBuff();
            this.SetPlayer(i, myCharacter);
        }

        switch (myDifficulty) {
            case EASY:
                for(int i = this.noPlayers; i < MAX_NO_PLAYERS; i++){
                    this.SetPlayer(i, new RobotEasy());
                }
                break;
            case HARD:
                for(int i = this.noPlayers; i < MAX_NO_PLAYERS; i++){
                    this.SetPlayer(i, new RobotHard());
                }
                break;
            default:
                break;
        }
    }

    static Character ChooseCharacter(Boolean[] myBooleans, Scanner sc){//GOOD
        CharacterE myCharacter = null;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Choose a character: ");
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
            case KAUE:
                myBooleans[3] = false;
                return new Kaue(myWeapon);
            case GALILEA:
                myBooleans[4] = false;
                return new Galilea(myWeapon);
            case GONZY:
                myBooleans[5] = false;
                return new Gonzy(myWeapon);
            default:
                return null;
        }
    }

    static Weapon ChooseWeapon(Scanner sc){//GOOD
        WeaponsE myWeapon = null;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Choose a weapon: ");
                String input = sc.nextLine().toUpperCase();

                myWeapon = WeaponsE.valueOf(input);
                valid = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Weapon! Try again.");
            }
        }

        switch (myWeapon) {
            case DEMONSWORD:
                return new Dsword();
            case FAN:
                return new Fan();
            case TORETO:
                return new Toreto();
            default:
                return null;
        }
    }

    public void Play(){
        while(true){
            for(int i = 0; i < noPlayers; i++){
                if(players[i].getHp() > 0){
                    players[i].Turn();
                }
            }

            for(int i = noPlayers; i < MAX_NO_PLAYERS; i++){
                players[i].Turn();
            }
        }
    }


    public static void main(String[] args) {
        System.err.println("======WELCOME TO BATTLE ROYAL======");

        Game myGame = CreateGame();

        System.out.println(myGame.getNoPlayers());
        for(int i = 0; i < MAX_NO_PLAYERS; i++){
            System.out.println(myGame.players[i].toString());
        }
    } 
}

/*
CHOSE NO PLAYERS
CHOOSE CHARACTERS/WEAPONS
APPLY WEAPON BUFF

GAME
    turn a
    choose affected
    check affected 
    arrege dead
    check win 
    next


*/
