import java.util.Scanner;
import java.io.File;

public class Day8 {
    public static void main(String[] args) throws Exception {
        File file = new File("input8.txt");
        Scanner sc = new Scanner(file);
        String seed = sc.nextLine().split(" ")[1];
        long start = 100000000000000 + Long.valueOf(sc.nextLine().split(" ")[2]);
        int length = Integer.valueOf(sc.nextLine().split(" ")[2]);
        StringBuilder sb = new StringBuilder(seed);
        for(int i = 0; sb.length() < start + length; i++) {
            String s = sb.substring(i, 2 * i + 1);
            int len = sb.length();
            for (char c : s.toCharArray()) {
                sb.insert(len, c);
            }
        }
        System.out.println(sb.substring(start - 1, start + length - 1));
    }
}
