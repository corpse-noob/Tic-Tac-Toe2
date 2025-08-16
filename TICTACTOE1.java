import java.util.Random;
import java.util.Scanner;

public class TICTACTOE1 {

    public static void main(String[] args) {
         
        System.out.println("\n WELCOME TO TIC-TAC-TOE\n");

        // create a gameboard
        char[][] gameboard = { { ' ', '|', ' ', '|', ' ' },
                { '-', '+', '-', '+', '-' },
                { ' ', '|', ' ', '|', ' ' },
                { '-', '+', '-', '+', '-' },
                { ' ', '|', ' ', '|', ' ' },
        };

        // print the gameboard
        printboard(gameboard);

        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        while (true) {

            // ask user for position
             
            int playerpos;
            do{
                System.out.println("enter a position(1-9) : ");
                playerpos=sc.nextInt();
                if(!checkvalidity(gameboard, playerpos)){
                    System.out.println("\n already occupied position . please enter valid position\n");
                }
            }while(!checkvalidity(gameboard, playerpos));
            // player chance
            placepiece(gameboard, playerpos, "player");
            printboard(gameboard);
            System.out.println("\n");
            if (boardfull(gameboard)) {
                System.out.println("\n it is a tie");
                break;
            }
            if (checkwinner(gameboard)) {
                System.out.println("\n congratulations!!, you win");
                break;
            }

            // cpu chance
            int cpupos;
            do{
             cpupos=random.nextInt(9)+1;
            }while(!checkvalidity(gameboard, cpupos));

            placepiece(gameboard, cpupos, "cpu");
            printboard(gameboard);
            System.out.println("\n");
            if (boardfull(gameboard)) {
                System.out.println("\n it is a tie");
                break;
            }
            if (checkwinner(gameboard)) {
                System.out.println("hehehe I win ");
                break;
            }
        }
        sc.close();
    }

    public static void printboard(char[][] gameboard) {
        for (int i = 0; i < gameboard.length; i++) {
            for (int j = 0; j < gameboard[i].length; j++) {
                System.out.print(gameboard[i][j]);
            }
            System.out.println();
        }
    }

    public static boolean checkvalidity(char[][]gameboard,int pos){
        if(pos==1 && gameboard[0][0]==' '){
            return true;
        }
        else if(pos==2 && gameboard[0][2]==' '){
            return true;
        }
        else if(pos==3 && gameboard[0][4]==' '){
            return true;
        }
        else if(pos==4 && gameboard[2][0]==' '){
            return true;
        }
        else if(pos==5 && gameboard[2][2]==' '){
            return true;
        }
        else if(pos==6 && gameboard[2][4]==' '){
            return true;
        }
        else if(pos==7 && gameboard[4][0]==' '){
            return true;
        }
        else if(pos==8 && gameboard[4][2]==' '){
            return true;
        }
        else if(pos==9 && gameboard[4][4]==' '){
            return true;
        }
        else{
            return false;
        }
        
    }

    public static void placepiece(char[][] gameboard, int pos, String user) {
        char symbol = ' ';
        
        if (user == "player") {
            symbol = 'x';
        } else if (user == "cpu") {
            symbol = 'o';
        }
        

        switch (pos) {
            case 1:
                gameboard[0][0] = symbol;
                break;
            case 2:
                gameboard[0][2] = symbol;
                break;
            case 3:
                gameboard[0][4] = symbol;
                break;
            case 4:
                gameboard[2][0] = symbol;
                break;
            case 5:
                gameboard[2][2] = symbol;
                break;
            case 6:
                gameboard[2][4] = symbol;
                break;
            case 7:
                gameboard[4][0] = symbol;
                break;
            case 8:
                gameboard[4][2] = symbol;
                break;
            case 9:
                gameboard[4][4] = symbol;
                break;

            default:
                System.out.println("\n invalid position");
                break;
        }
        
    }

    
    public static boolean boardfull(char[][] gameboard) {

        for (int i = 0; i < gameboard.length; i++) {
            for (int j = 0; j < gameboard[i].length; j++) {
                if (gameboard[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean checkwinner(char[][] gameboard) {
        // check rows
        if ((gameboard[0][0] == gameboard[0][2] && gameboard[0][2] == gameboard[0][4] && gameboard[0][0] != ' ') ||
                (gameboard[2][0] == gameboard[2][2] && gameboard[2][2] == gameboard[2][4] && gameboard[2][0] != ' ') ||
                (gameboard[4][0] == gameboard[4][2] && gameboard[4][2] == gameboard[4][4] && gameboard[4][0] != ' ')) {
            return true;
        }
        // check columns
        if ((gameboard[0][0] == gameboard[2][0] && gameboard[2][0] == gameboard[4][0] && gameboard[0][0] != ' ') ||
                (gameboard[0][2] == gameboard[2][2] && gameboard[2][2] == gameboard[4][2] && gameboard[0][2] != ' ') ||
                (gameboard[0][4] == gameboard[2][4] && gameboard[2][4] == gameboard[4][4] && gameboard[0][4] != ' ')) {
            return true;
        }
        // check diagonals
        if ((gameboard[0][0] == gameboard[2][2] && gameboard[2][2] == gameboard[4][4] && gameboard[0][0] != ' ') ||
                (gameboard[0][4] == gameboard[2][2] && gameboard[2][2] == gameboard[4][0] && gameboard[0][4] != ' ')

        ) {
            return true;
        }
        return false;
    }
}
