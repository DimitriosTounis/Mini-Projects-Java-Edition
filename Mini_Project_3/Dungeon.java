import java.util.Scanner;
import java.util.Random;

public class Dungeon {
    public static void main(String[] args){
        // Dungeon Crawler (Mini Project 3).

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        char[][] map = {
                "##########".toCharArray(),
                "#........#".toCharArray(),
                "#.##..#..#".toCharArray(),
                "#....##..#".toCharArray(),
                "#.#......#".toCharArray(),
                "#...#..#.#".toCharArray(),
                "##########".toCharArray()
        };

        char playerCharacter = 'P';
        int playerRow = 1;
        int playerColumn = 1;

        char treasureItem = 'T';
        int totalTreasure = 3;

        char monsterCharacter = 'M';

        map[playerRow][playerColumn] = playerCharacter;

        placeRandomly(random, map, treasureItem, totalTreasure);
        placeRandomly(random, map, monsterCharacter, 3);

        int health = 100;
        int monsterDamage = 50;
        int collectedTreasure = 0;
        int playerScore = 0;
        boolean isRunning = true;

        while(isRunning){
            printMap(map);
            System.out.println("*================================================*");
            System.out.println("Health: " + health + " HP" + " | " + "Player Score: " + playerScore + "pts");
            System.out.println("Treasure Collected: " + collectedTreasure + " / " + totalTreasure);
            System.out.println("*================================================*");
            System.out.print("Move (UP/DOWN/LEFT/RIGHT): ");
            String move = scanner.next().toLowerCase();

            int newRow = playerRow;
            int newColumn = playerColumn;

            switch (move){
                case "up" -> newRow--;
                case "down" -> newRow++;
                case "left" -> newColumn--;
                case "right" -> newColumn++;
                default -> {
                    System.out.println("Invalid Choice!! Please choose one of the following (UP/DOWN/LEFT/RIGHT)");
                    continue;
                }
            }
            if(map[newRow][newColumn] == '#'){
                System.out.println("You hit a wall!! Try again");
                continue;
            }

            if(map[newRow][newColumn] == 'T'){
                System.out.println("You found a treasure!! You have gained 30pts!!");
                collectedTreasure++;
                playerScore += 30;
            }
            else if(map[newRow][newColumn] == 'M'){
                System.out.println("You run into a MONSTER!!" + monsterDamage + " Damage dealt.");
                health -= monsterDamage;
            }

            map[playerRow][playerColumn] = '.';
            map[newRow][newColumn] = playerCharacter;
            playerRow = newRow;
            playerColumn = newColumn;

            if(collectedTreasure == totalTreasure){
                printMap(map);
                System.out.println("*******************************************");
                System.out.println("     YOU WIN!!! Treasure collected: " + collectedTreasure + " / " + totalTreasure);
                System.out.println("*******************************************");

                isRunning = false;
            }
            else if(health <= 0){
                System.out.println("===========================================");
                System.out.println("               You Lost!!!");
                System.out.println("===========================================");

                isRunning =false;
            }

        }

        scanner.close();
    }
    static void printMap(char[][] map){
        for(int i = 0; i < map.length; i++){
            for(int j = 0; j < map[i].length; j++){
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void placeRandomly(Random random, char[][] map, char symbol, int count){
        for(int i = 0; i < count; i++){
            int row;
            int col;
            do{
                row = random.nextInt(map.length);
                col = random.nextInt(map[0].length);
            } while(map[row][col] != '.');
            map[row][col] = symbol;
        }
    }
}