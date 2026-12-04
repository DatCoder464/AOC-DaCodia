import java.util.Scanner;
import java.io.File;

public class Day3 {
    public static void main(String[] args) throws Exception {
        File file = new File("input3.txt");
        Scanner sc = new Scanner(file);
        int size = 141;
        boolean[][] map = new boolean[size][size];
        int j = 0;
        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            for(int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);
                if(c == '#') {
                    map[x][j] = true;
                }

            }
            j++;
        }

        int count = 0;

        for(int x = 0; x < size; x++) {
            for(int y = 0; y < size; y++) {
                for(int i = 1; i < size - (x > y ? x : y); i++) {
                    for(int r = 0; r < i; r++) {
                        if(map[x + r][y] && map[x][y + i - r] && map[x + i][y + r] && map[x + i - r][y + i]) {
                            count++;
                        }
                    }
                }
            }
        }

        System.out.println(count);
    }
}