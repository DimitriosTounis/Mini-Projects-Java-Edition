import java.util.Random;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args){
        // Hangman Game (Mini Project #1)

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] legacyWords = {"Pineapple", "Pyramid", "Temperature", "Indecisive", "Intelligence", "Cantaloupe"};

        String[] countries = {"Brazil", "Norway", "Thailand", "Argentina", "Portugal", "Canada", "Mexico", "Egypt", "Japan", "Germany",
                "Sweden", "Greece", "Morocco", "Vietnam", "Australia", "Ireland", "Kenya", "Peru", "Iceland", "Switzerland",
                "Madagascar", "Philippines", "Netherlands", "Kazakhstan"};

        String[] sports = {"Basketball", "Volleyball", "Fencing", "Football", "Tennis", "Baseball", "Swimming", "Cycling", "Boxing", "Wrestling",
                "Gymnastics", "Archery", "Badminton", "Rugby", "Cricket", "Hockey", "Golf", "Skiing", "Surfing", "Rowing",
                "Snowboarding", "Skateboarding"};

        String[] jobs = {"Plumber", "Architect", "Firefighter", "Doctor", "Teacher", "Engineer", "Electrician", "Carpenter", "Pilot", "Lawyer",
                "Dentist", "Journalist", "Photographer", "Mechanic", "Pharmacist", "Chef", "Farmer", "Librarian", "Scientist", "Accountant",
                "Baker", "Nurse", "Judge"};

        String[] animals = {"Elephant", "Giraffe", "Kangaroo", "Penguin", "Dolphin", "Crocodile", "Cheetah", "Octopus", "Squirrel", "Hedgehog",
                "Flamingo", "Gorilla", "Rhinoceros", "Butterfly", "Jellyfish", "Chameleon", "Porcupine", "Leopard", "Ostrich", "Hippopotamus",
                "Tiger", "Zebra", "Rabbit", "Monkey", "Turtle", "Parrot", "Salamander", "Chimpanzee", "Woodpecker", "Grasshopper"};

        String[] foods = {"Lasagna", "Pancake", "Omelette", "Spaghetti", "Burrito", "Hamburger", "Sandwich", "Croissant", "Risotto", "Moussaka",
                "Souvlaki", "Pizza", "Sushi", "Taco", "Dumpling", "Waffle", "Pretzel", "Meatball", "Noodles", "Popcorn",
                "Bagel", "Salad", "Steak", "Cheesecake", "Quesadilla", "Cheeseburger", "Gingerbread", "Marshmallow"};

        String[] fruits = {"Mango", "Pomegranate", "Blueberry", "Pineapple", "Strawberry", "Watermelon", "Banana", "Cherry", "Apricot", "Kiwi",
                "Raspberry", "Papaya", "Coconut", "Grapefruit", "Tangerine", "Avocado", "Lychee", "Blackberry", "Nectarine", "Cantaloupe"};

        System.out.println(BRIGHT_PURPLE + "===================================================" + RESET);
        System.out.println(BRIGHT_WHITE + "         WELCOME TO THE HANGMAN GAME               " + RESET);
        System.out.println(BRIGHT_PURPLE + "===================================================" + RESET);

        System.out.print(BRIGHT_GREEN + "Do you wish to start? (Y/N): " + RESET);
        String yesOrNo = scanner.next().toUpperCase();

        while(!yesOrNo.equals("Y") && !yesOrNo.equals("N")){
            System.out.print(BRIGHT_RED + "Please enter Y or N: " + RESET);
            yesOrNo = scanner.next().toUpperCase();
        }

        if (yesOrNo.equals("Y")){

            System.out.println("Choose a category:");
            System.out.println("1. Countries");
            System.out.println("2. Sports");
            System.out.println("3. Jobs");
            System.out.println("4. Animals");
            System.out.println("5. Fruits");
            System.out.println("6. Foods");
            System.out.println("7. Legacy words");
            System.out.println(BRIGHT_PURPLE + "===================================================" + RESET);
            System.out.print("Your choice: ");

            int choice = scanner.nextInt();

            while(choice > 7 || choice < 1){
                System.out.print(BRIGHT_RED + "That is an invalid choice! Try again: " + RESET);
                choice = scanner.nextInt();
            }

            String[] words;

            switch (choice){
                case 1 -> words = countries;
                case 2 -> words = sports;
                case 3 -> words = jobs;
                case 4 -> words = animals;
                case 5 -> words = fruits;
                case 6 -> words = foods;
                default -> words = legacyWords;
            }

            int lives = 6;   // legacy words keep 6

            if (choice != 7){
                System.out.print("Select a difficulty (Easy / Medium / Hard): ");
                String difficulty = scanner.next().toLowerCase();

                while (!difficulty.equals("easy") && !difficulty.equals("medium") && !difficulty.equals("hard")) {
                    System.out.print(BRIGHT_RED + "Please type Easy, Medium or Hard: " + RESET);
                    difficulty = scanner.next().toLowerCase();
                }

                switch(difficulty){
                    case "easy" -> {
                        words = filterByLength(words, 1, 6);
                        lives = 8;
                    }
                    case "medium" -> {
                        words = filterByLength(words, 7, 9);
                        lives = 6;
                    }
                    default -> {
                        words = filterByLength(words, 10, 99);
                        lives = 5;
                    }
                }
            }

            int maxLives = lives;

            int index = random.nextInt(words.length);
            String secretWord = words[index].toLowerCase();
            char[] revealedWord = new char[secretWord.length()];

            for (int i = 0; i < secretWord.length(); i++){
                revealedWord[i] = '_';
            }

            while (lives > 0){
                printHangman(lives, maxLives);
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
                printHangman(0, maxLives);
                System.out.println(BRIGHT_RED + "Game over! The word was " + RESET + secretWord + BRIGHT_RED + "." + RESET);
            }
        }
        else {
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
    static void printHangman(int lives, int maxLives){
        String[] stages = {
                "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
                "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
                "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
                "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
                "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
                "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
                "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
        };

        int wrongGuesses = maxLives - lives;
        int stage = wrongGuesses * (stages.length - 1) / maxLives;

        System.out.println(BRIGHT_YELLOW + stages[stage] + RESET);
    }
    static String[] filterByLength(String[] words, int min, int max){

        int count = 0;
        for (String word : words){
            if (word.length() >= min && word.length() <= max){
                count++;
            }
        }

        String[] result = new String[count];
        int i = 0;
        for (String word : words){
            if (word.length() >= min && word.length() <= max){
                result[i] = word;
                i++;
            }
        }

        return result;
    }
    // Colors Used.
    static final String BRIGHT_BLACK  = "\u001B[90m";
    static final String BRIGHT_RED    = "\u001B[91m";
    static final String BRIGHT_GREEN  = "\u001B[92m";
    static final String BRIGHT_YELLOW = "\u001B[93m";
    static final String BRIGHT_BLUE   = "\u001B[94m";
    static final String BRIGHT_PURPLE = "\u001B[95m";
    static final String BRIGHT_CYAN   = "\u001B[96m";
    static final String BRIGHT_WHITE  = "\u001B[97m";
    static final String RESET = "\u001B[0m";
}