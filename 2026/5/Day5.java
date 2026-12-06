import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.io.File;

public class Day5 {
    public static Set<Integer> unique = new HashSet<>();

    public static void main(String[] args) throws Exception {
        File file = new File("input5.txt");
        Scanner sc = new Scanner(file);
        String[] options = sc.nextLine().split(" ");

        calculate(options, 0);

        int sum = 0;
        for(Integer i : unique) {
            sum += i;
        }

        System.out.println(sum);
    }

    public static void calculate(String[] arr, int seed) {
        for(String s1 : arr) {
            int result = seed;
            String s2 = s1.substring(1, s1.length() - 1);
            if(s2.charAt(0) == '*') {
                String s3 = s2.substring(1);
                int num = Integer.valueOf(s3);
                result *= num;
            } else if(s2.charAt(0) == '/') {
                String s3 = s2.substring(1);
                int num = Integer.valueOf(s3);
                result /= num;
            } else if(s2.equals("bksp")) {
                result /= 10;
            } else if(s2.equals("oct")) {
                String r1 = Integer.toOctalString(result);
                result = Integer.valueOf(r1);
            } else if(s2.contains("->")) {
                String[] s3 = s2.split("->");
                String r1 = String.valueOf(result);
                r1 = r1.replace(s3[0].charAt(0), s3[1].charAt(0));
                result = Integer.valueOf(r1);
            } else {
                int num = Integer.valueOf(s2);
                result *= 10;
                result += num;
            }

            if(result < 10000 && !unique.contains(result)) {
                System.out.println(result);
                unique.add(result);
                calculate(arr, result);
            }
        }
        return;
    }
}
