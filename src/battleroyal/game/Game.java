package battleroyal.game;

import battleroyal.characters.*;
import battleroyal.characters.Character;
import battleroyal.weapons.*;
import battleroyal.enums.*;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Game {
//VARS
    public final static Integer MAX_PLAYERS = 6;
    public final static Integer MAX_NO_CHARACTERS = 6;
    private Scanner sc = new Scanner(System.in);
    private Integer round;
    private Difficulty difficulty;
    private Integer noPlayers;
    private Character[] players;

//CONSTRUCTOR
    public Game(Integer noPlayers, Difficulty difficulty, Scanner sc){
        this.round = 0;
        this.difficulty = difficulty;
        this.noPlayers = noPlayers;
        this.players = new Character[MAX_PLAYERS];
        this.sc = sc;
    }
    
//SETTERS & GETTERS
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
    public void setPlayer(int index, Character player) {
        this.players[index] = player;
    }

//METHODS
    public void displayCharacters(){
        for(int i = 0; i < MAX_PLAYERS; i++){
            if(players[i].getIsAlive()){
                System.out.println((i+1) + ". " + this.players[i].toString());
            }else{
                System.out.println((i+1) +". is dead.");
            }
        }
    }

    static Game createGame(){
        Scanner sc = new Scanner(System.in);

        int myNoPlayers = 0;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter number of players : ");
                myNoPlayers = sc.nextInt();
                sc.nextLine();

                if (myNoPlayers > MAX_PLAYERS) {
                    throw new Exception("The number must be <=" + MAX_PLAYERS);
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
        Difficulty myDifficulty = null;

        while (!valid) {
            try {
                System.out.print("Choose a difficulty (EASY, HARD):");
                String input = sc.nextLine().toUpperCase();

                myDifficulty = Difficulty.valueOf(input);
                valid = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Character! Try again.");
            }
        }

        Game myGame = new Game(myNoPlayers, myDifficulty, sc);
        myGame.initializePlayers(myDifficulty, myGame.sc);

        return myGame;
    }

    public void initializePlayers(Difficulty myDifficulty, Scanner sc){
        Boolean[] myBooleans = new Boolean[MAX_NO_CHARACTERS];
        Arrays.fill(myBooleans, true);
        Character myCharacter = null;
        

        for(int i = 0; i < this.noPlayers; i++){
            myCharacter = chooseCharacter(myBooleans, i, sc);
            myCharacter.applyWeaponBuff();
            this.setPlayer(i, myCharacter);
        }

        switch (myDifficulty) {
            case EASY:
                for(int i = this.noPlayers; i < MAX_PLAYERS; i++){
                    this.setPlayer(i, new RobotEasy("Robot" + (i+1)));
                }
                break;
            case HARD:
                for(int i = this.noPlayers; i < MAX_PLAYERS; i++){
                    this.setPlayer(i, new RobotHard("Robot" + (i+1)));
                }
                break;
            default:
                break;
        }
    }

    static Character chooseCharacter(Boolean[] myBooleans, int n,  Scanner sc){
        CharacterType myCharacter = null;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.println();
                showAllCharacters();
                System.out.print("\nPlayer." + (n+1) + " Choose a character: ");
                String input = sc.nextLine().toUpperCase();

                myCharacter = CharacterType.valueOf(input);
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

        Weapon myWeapon = chooseWeapon(sc);
        myBooleans[myCharacter.getId()] = false;

        switch (myCharacter) {
            case EVA:
                return new Eva(myWeapon);
            case ELISEO:
                return new Eliseo(myWeapon);
            case KARLA:
                return new Karla(myWeapon);
            case KAUE:
                return new Kaue(myWeapon);
            case GALILEA:
                return new Galilea(myWeapon);
            case GONZY:
                return new Gonzy(myWeapon);
            default:
                return null;
        }
    }

    static void showAllCharacters(){
        System.out.println("[[[SUPPORT +2 stm]]]");
        System.out.println("[EVA] Brillante arconte canadiense que tiene habilidades heredadas de sus ancestros. Es capaz de crear pociones con propiedades curativas muy potentes. Al ser tan poderosa, solo se le permite utilizar dicha poción una única vez.");
        System.out.println("[ELISEO] Arconte de origen egipcio, utiliza prácticas egipcias para envolver a su enemigo y quitarle vida poco a poco para regenerarse a él mismo.");
        System.out.println("[[[DAMAGE +15 atk]]]");
        System.out.println("[KARLA] Arquera experimentada de origen mexicano, puede untar sus flechas con una salsa especial, la cual realiza una explosión que deja medio muertos a todos los individuos que se encuentren a su alrededor.");
        System.out.println("[KAUE] Arconte de origen brasileño, domina los conocimientos estratégicos y militares necesarios para asegurar una ejecución firme y limpia. No se deja pisar por nadie y lucha para terminar su jornada con éxito.");
        System.out.println("[[[TANK +50 hp]]]");
        System.out.println("[GALILEA] Arconte de origen griego que puede invocar un escudo gigante en forma del famoso caballo de Troya. Al lanzar el escudo hacia adelante, su fuerza hace caer a todos enemigos, independientemente de su estado, aturdiéndolos durante un turno.");
        System.out.println("[GONZY] Arconte de origen ruso, tiene conocimientos de ritos prohibidos y su sabiduría es infravalorada por todos. Utiliza conjuros para abrirse paso y revelar información del enemigo en su beneficio. ");
    }

    static Weapon chooseWeapon(Scanner sc){
        WeaponType myWeapon = null;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.println();
                showAllWeapons();
                System.out.println();
                System.out.print("Choose a weapon: ");
                String input = sc.nextLine().toUpperCase();

                myWeapon = WeaponType.valueOf(input);
                valid = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Weapon! Try again.");
            }
        }

        switch (myWeapon) {
            case DBSWORD:
                return new Dbsword();
            case CHIMERA:
                return new Chimera();
            case TORETO:
                return new Toreto();
            case DREAD:
                return new Dread();
            case FROSTBITE:
                return new Frostbite();
            case LOKI:
                return new Loki();  
            case ECLIPSE:
                return new Eclipse();   
            case TITAN:
                return new TH();    
            case KRYON:
                return new Kryon();
            case TEMPO:
                return new Tempo();
            case AEGIS:
                return new Aegis();
            default:
                return null;
        }
    }

    static void showAllWeapons(){
        System.out.println(new Dbsword().describe());
        System.out.println(new Dbsword().toString());
        System.out.println(new Aegis().describe());
        System.out.println(new Aegis().toString());
        System.out.println(new Chimera().describe());
        System.out.println(new Chimera().toString());
        System.out.println(new Dread().describe());
        System.out.println(new Dread().toString());
        System.out.println(new Frostbite().describe());
        System.out.println(new Frostbite().toString());
        System.out.println(new Loki().describe());
        System.out.println(new Loki().toString());
        System.out.println(new Eclipse().describe());
        System.out.println(new Eclipse().toString());
        System.out.println(new TH().describe());
        System.out.println(new TH().toString());
        System.out.println(new Kryon().describe());
        System.out.println(new Kryon().toString());
        System.out.println(new Tempo().describe());
        System.out.println(new Tempo().toString());
        System.out.println(new Toreto().describe());
        System.out.println(new Toreto().toString());
    }

    public void play(){
        while(true){
            this.nextRound();            
            System.out.println("\n[[[ROUND NO " + this.getRound() + "]]]");
            for(int i = 0; i < noPlayers; i++){
                if(players[i].getIsAlive()){
                    this.ChooseAction(players[i], i);
                    if (checkWin()) return;
                }
            }

            for(int i = noPlayers; i < MAX_PLAYERS; i++){
                if(players[i].getIsAlive()){
                    turnRobot(players[i]);
                    if (checkWin()) return;
                }
            }   
        }
    }

    public void nextRound(){
        this.round ++;
        
        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            writer.write("[[ROUND " + this.getRound() +"]]\n");
        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }

        if (this.getRound() % 3 == 0){ 
            for(int i = 0; i < MAX_PLAYERS; i ++){
                players[i].incStm(3);
            }
        }else{
            for(int i = 0; i < MAX_PLAYERS; i ++){
                players[i].incStm();
            }
        }

        displayCharacters();
    }

    public Boolean checkWin(){
        int leftALive = 0;

        for(int i = 0; i < MAX_PLAYERS; i++){
            if (players[i].getIsAlive()){
                leftALive ++;
            }
        }

        if(leftALive == 1){
            return true;
        }

        return false;
    }

    public void ChooseAction(Character myCharacter, int n){
        ActionType myAction = null;
        boolean valid = false;
        int other;

        while (!valid) {
            try {
                System.out.print("\nPlayer " + (n+1) + ".\n" + myCharacter.describe() + "\n\nChoose an action: ");
                String input = sc.nextLine().toUpperCase();

                myAction = ActionType.valueOf(input);
                if (myCharacter.getStm() < myAction.getStmCost()) {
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
                other = ChooseEnemy(n);
                myCharacter.normalAtk(this.players[other]);
                break;
            case SKILL:
                myCharacter.skill();
                break;
            case ULT:
                other = ChooseEnemy(n);
                myCharacter.ult(this.players[other]);
                break;
        }  

        System.out.println();
    }

    public int ChooseEnemy(int n){
        boolean valid = false;
        int mynum = -1;

        while (!valid) {
            try {
                System.out.println();
                this.displayCharacters();
                System.out.print("\nPlayer " + (n+1) + ". Choose who to attack: ");
                mynum = sc.nextInt();
                sc.nextLine();
                mynum -=1;

                if ((mynum < 0) || (mynum >= MAX_PLAYERS)) {
                    throw new Exception("Not a valid player!");
                }
                if (players[mynum].getIsAlive() == false) {
                    throw new Exception("Player choosen is already dead.");
                }
                valid = true;

            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Please enter an integer.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        return mynum;
    }

    public void turnRobot(Character robot){
        Random random = new Random();
        int mynum = random.nextInt(6);
        while (!players[mynum].getIsAlive()){
            mynum = random.nextInt(6);
        }
        Character other = players[mynum];

        robot.normalAtk(other);
        System.out.println();
    }

    public Character getWinner(){
        for(int i = 0; i < MAX_PLAYERS; i++){
            if(players[i].getIsAlive()){
                return players[i];
            }
        }
        return null;
    }

    public void saveResults() {
        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("results.txt", true))) {
            writer.write("-------------------------");
            writer.newLine();

            writer.write("Date: " + LocalDate.now());
            writer.newLine();

            writer.write("Players: " + noPlayers);
            writer.newLine();

            writer.write("Difficulty: " + difficulty);
            writer.newLine();

            writer.write("Rounds: " + round);
            writer.newLine();

            writer.write("Winner: " + getWinner().getName());
            writer.newLine();

            writer.write("-------------------------");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }

//MAIN
    public static void main(String[] args) {
        System.err.println("\n\n====== WELCOME TO BATTLE ROYALE ======");

        Game myGame = createGame();
        myGame.play();
        System.out.println(myGame.getWinner().wins());

        myGame.saveResults();
    
    } 
}