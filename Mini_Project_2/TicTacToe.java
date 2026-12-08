import java.util.Scanner;

public class TicTacToe {
    static final String RESET = "\u001B[0m";
    static final String BRIGHT_BLACK  = "\u001B[90m";
    static final String BRIGHT_RED    = "\u001B[91m";
    static final String BRIGHT_GREEN  = "\u001B[92m";
    static final String BRIGHT_YELLOW = "\u001B[93m";
    static final String BRIGHT_BLUE   = "\u001B[94m";
    static final String BRIGHT_PURPLE = "\u001B[95m";
    static final String BRIGHT_CYAN   = "\u001B[96m";
    static final String BRIGHT_WHITE  = "\u001B[97m";

    public static void main(String[] args){
        //Tic-tac-toe (Mini Project 2)

        Scanner scanner = new Scanner(System.in);

        char[][] board = new char[3][3];

        int playerScoreX = 0;
        int playerScoreO = 0;
        boolean isRunning = true;

        while(isRunning){
            for (int i = 0; i < board.length; i++){
                for (int j = 0; j < board[i].length; j++){
                    board[i][j] = ' ';
                }
            }

            char currentPlayer = 'X';
            while(true){
                System.out.println(BRIGHT_YELLOW + "=========================================" + RESET);
                System.out.println(BRIGHT_RED + "Player X Score: " + RESET + playerScoreX);
                System.out.println(BRIGHT_BLUE + "Player O Score: " + RESET + playerScoreO);
                System.out.println();
                printBoard(board);

                System.out.println(BRIGHT_YELLOW + "****************************************" + RESET);
                System.out.println(BRIGHT_WHITE + "Player " + playerColor(currentPlayer) + currentPlayer +  RESET + ", your move." + RESET);
                System.out.println(BRIGHT_YELLOW + "****************************************" + RESET);

                int row = validNumberCheck(scanner, BRIGHT_BLUE + "Choose a row (1-3): " + RESET);
                int column = validNumberCheck(scanner, BRIGHT_CYAN + "Choose a column (1-3): " + RESET);

                if (board[row - 1][column - 1] != ' '){
                    System.out.println("This spot is" + BRIGHT_RED + " TAKEN " + RESET + " try an empty spot instead.");
                    continue;
                }

                board[row -1][column -1] = currentPlayer;
                if(hasWon(board, currentPlayer)){
                    System.out.println();
                    if(currentPlayer == 'X'){
                        playerScoreX ++;
                    }
                    else{
                        playerScoreO ++;
                    }
                    break;
                }
                else if(drawCheck(board)){
                    System.out.println(BRIGHT_YELLOW + "===============================" + RESET);
                    printBoard(board);
                    System.out.println();
                    System.out.println(BRIGHT_YELLOW + "It's a draw!" + RESET);
                    break;
                }

                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }

            System.out.println();
            System.out.println("Do you wish to continue playing? (Yes/No): ");
            String answer = scanner.next();

            isRunning = answer.equalsIgnoreCase("yes") ? true : false;
        }

        scanner.close();

    }

    static void printBoard(char[][] board){
        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[i].length; j++){
                System.out.print(" " + board[i][j] + " ");
                if (j < board[i].length - 1){
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < board.length - 1){
                System.out.println("---+---+---");
            }
        }
    }
    static boolean hasWon(char[][] board, char player){
        String winMessage = playerColor(player) + "Player " + player + " has won the game!!" + RESET;

        for (int i = 0; i < board.length; i++){
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player){
                System.out.println();
                printBoard(board);
                System.out.println();
                System.out.println(winMessage);
                return true;
            }
        }
        for (int j = 0; j < board.length; j++){
            if (board[0][j] == player && board[1][j] == player && board[2][j] == player){
                System.out.println();
                printBoard(board);
                System.out.println();
                System.out.println(winMessage);
                return true;
            }
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player){
            System.out.println();
            printBoard(board);
            System.out.println();
            System.out.println(winMessage);
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player){
            System.out.println();
            printBoard(board);
            System.out.println();
            System.out.println(winMessage);
            return true;
        }

        return false;
    }
    static boolean drawCheck(char[][] board){
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board.length; j++){
                if(board[i][j] == ' '){
                    return false;
                }
            }
        }
        return true;
    }
    static int validNumberCheck(Scanner scanner, String prompt){
        int number;
        do {
            System.out.print(prompt);
            while(!scanner.hasNextInt()){
                scanner.next();
                System.out.println(BRIGHT_RED + "That is not a valid number. Please try again: " + RESET);
            }

            number = scanner.nextInt();
            if (number < 1 || number > 3){
                System.out.println(BRIGHT_RED + "Invalid input!! You are playing on a 3x3 grid." + RESET);
            }

        } while((number < 1 || number > 3));

        return number;
    }
    static String playerColor(char player){
        return (player == 'X') ? BRIGHT_RED : BRIGHT_BLUE;
    }
}