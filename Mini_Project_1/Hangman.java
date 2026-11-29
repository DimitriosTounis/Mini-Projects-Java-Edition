import java.util.Random;
import java.util.Scanner;

public class Hangman {
    static final String BRIGHT_BLACK  = "\u001B[90m";
    static final String BRIGHT_RED    = "\u001B[91m";
    static final String BRIGHT_GREEN  = "\u001B[92m";
    static final String BRIGHT_YELLOW = "\u001B[93m";
    static final String BRIGHT_BLUE   = "\u001B[94m";
    static final String BRIGHT_PURPLE = "\u001B[95m";
    static final String BRIGHT_CYAN   = "\u001B[96m";
    static final String BRIGHT_WHITE  = "\u001B[97m";
    static final String RESET = "\u001B[0m";

    public static void main(String[] args){
        // Hangman Game (Mini Project #1)

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] words = {"Pineapple", "Pyramid", "Temperature", "Indecisive", "Intelligence", "Cantaloupe"};

        int index = random.nextInt(words.length);
        String secretWord = words[index].toLowerCase();
        char[] revealedWord = new char[secretWord.length()];

        for (int i = 0; i < secretWord.length(); i++){
            revealedWord[i] = '_';
        }

        System.out.println(BRIGHT_PURPLE + "===================================================" + RESET);
        System.out.println(BRIGHT_WHITE + "         WELCOME TO THE HANGMAN GAME               " + RESET);
        System.out.println(BRIGHT_PURPLE + "===================================================" + RESET);

        System.out.print(BRIGHT_GREEN + "Do you wish to start? (Y/N): " + RESET);
        String yesOrNo = scanner.next().toUpperCase();

        while(!yesOrNo.equals("Y") && !yesOrNo.equals("N")){
            System.out.print(BRIGHT_RED + "Please enter Y or N: " + RESET);
            yesOrNo = scanner.next().toUpperCase();
        }

        if (yesOrNo.equalsIgnoreCase("Y")){
            int lives = 6;

            while (lives > 0){
                System.out.println(BRIGHT_GREEN + "Lives left: " + RESET + lives);
                printWord(revealedWord);

                System.out.print("Guess a letter: ");
                char guess = scanner.next().toLowerCase().charAt(0);

                boolean isFound = false;
                for (int i = 0; i < secretWord.length(); i++){
                    if (guess == secretWord.charAt(i)){
                        revealedWord[i] = guess;
                        isFound = true;
                    }
                }
                if(isWordGuessed(revealedWord)){
                    System.out.println(BRIGHT_PURPLE + "====================================================" + RESET);
                    printWord(revealedWord);
                    System.out.println(BRIGHT_GREEN + "You found the word congrats!!" + RESET);
                    System.out.println(BRIGHT_PURPLE + "====================================================" + RESET);
                    break;
                }
                if (!isFound){
                    System.out.println(BRIGHT_RED + "Wrong! Try again." + RESET);
                    lives--;
                }
            }
            if (lives == 0){
                System.out.println(BRIGHT_RED + "Gamer over! The word was " + RESET + secretWord + BRIGHT_RED + "." + RESET);
            }
        }
        else if (yesOrNo.equalsIgnoreCase("N")){
            System.out.println(BRIGHT_BLUE + "Have a nice day!!" + RESET);
        }

        scanner.close();

    }
    static void printWord(char[] revealedWord){
        for (char letter : revealedWord){
            System.out.print(letter + " ");
        }
        System.out.println();
    }
    static boolean isWordGuessed(char[] revealedWord){
        for (char underscore : revealedWord){
            if(underscore == '_'){
                return false;
            }
        }
        return true;
    }
}