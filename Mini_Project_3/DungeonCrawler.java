import java.util.Scanner;
import java.util.Random;

public class DungeonCrawler {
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
        int treasureRow = random.nextInt(map.length);
        int treasureColumn = random.nextInt(map[0].length);

        char monsterCharacter = 'M';
        int monsterRow = random.nextInt(map.length);
        int monsterColumn = random.nextInt(map[0].length);

        map[playerRow][playerColumn] = playerCharacter;

        printMap(map);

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
                col = random.nextInt(map[i].length);
            } while(map[row][col] != '.');
            map[row][col] = symbol;
        }
    }
}
