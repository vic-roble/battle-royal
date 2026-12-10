package battleRoyal;
import java.util.Scanner;


public class Game {
    public final static Integer MAX_NO_PLAYERS = 6;
    public final static Integer MAX_NO_CHARACTERS = 6;
    private Integer round;
    private Integer noPlayers;
    private Character[] players;
    private Integer leftALive; //ADD THIS CHARACTERISTIC

    /*
    public enum DiaSemana {
        LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
    }
    public enum  {
        LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
    }
    */

    public Game(Integer noPlayers){
        this.round = 0;
        this.noPlayers = noPlayers;
        this.players = new Character[noPlayers];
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
    /* 
    public void setPlayers(Character[] players) {
        this.players = players;
    }
    */

    public void setPlayers(){
        Boolean[] myBooleans = new Boolean[MAX_NO_CHARACTERS]; //MUST BE EASIER WAY TO DO THS
        for(int i = 0; i < MAX_NO_PLAYERS; i++){
            myBooleans[i] = true;
        }

        for(int i = 0; i < this.noPlayers; i++){
            this.players[i] = ChooseCharacter(myBooleans);
        }
    }

    static Character ChooseCharacter(Boolean[] myBooleans){
        //TODO
        Scanner scanner = new Scanner(System.in);

        System.out.println("Characters description and their abilities");
        Integer myCharacter = scanner.nextInt(); //error handling!!!!!1
        while(myBooleans[myCharacter] == false){
            System.out.println("That character is already choosen. Choose another one");
            myCharacter = scanner.nextInt();
        }
        scanner.close();

        Weapon myWeapon = ChooseWeapon();
        myBooleans[myCharacter - 1] = false; //CREATING A COPY OF BOOLEANS?
        switch (myCharacter) {
            case 1:
                return new Eva(myWeapon);
            case 2:
                return new Karla(myWeapon);
            default:
                return new Kaue(myWeapon);
        }

    }
    static Weapon ChooseWeapon(){
        //TODO
        Scanner scanner = new Scanner(System.in);
        System.out.println("Weapons description and their accuracy");
        Integer myWeapon = scanner.nextInt(); //error handling!!!!!1
        scanner.close();

        switch (myWeapon) {
            case 1:
                return new Dsword();
            case 2:
                return new Fan();
            default:
                return new Toreto();
        }
    }

    public Boolean CheckWin(){ //RETURNS TRUE IF THERE IS A WINNER
        int i = 0;

        while (true) {
            if (this.players[i].getHp() > 0){
                i++;
                break;
            }
            i++;
        }
        while(i < this.noPlayers){
            if (this.players[i].getHp() > 0){
                return false;
            }
        }

        return true;
    }

    public void Turn(Character playerInTurn){
        Scanner scanner = new Scanner(System.in);
        System.out.println("SELECT ABILITY: ");//ADD DESCRIPTION
        System.out.println("SELECT AFFECTED: ");//ADD DESCRIPTION
        switch (playerInTurn) { //??CAN DO SWITCH WITH CHARACTER
            case value:
                
                break;
        
            default:
                break;
        }

        //CHECK AFFECTED, HP NEVER LESS THAN 0 AND MESSAGE FOR BEING DEAD

        scanner.close();
    }

    public Character MyGame(){
        for(int i = 0; i < noPlayers; i ++){
            Turn(this.players[i]);
            this.CheckWin();
        }

        this.round ++;
        //RETURN WINNER
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        //CHOOSE NUMBER OF CHARACTERS
        System.err.println("WELCOME");
        System.err.println("Enter number of players: "); //ADD ERROR HANDLING!!!!!!!
        Integer noPlayers = scanner.nextInt();
        while(noPlayers > MAX_NO_PLAYERS){
            System.out.println("Invalid. Max number of players is " + MAX_NO_PLAYERS + "."); 
            System.err.println("Enter number of players: ");
            noPlayers = scanner.nextInt();
        }

        //scanner.close();


        //PLAYER CHOOSING CHARACTERS
        Game myGame = new Game(noPlayers);
        myGame.setPlayers();

        while()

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
