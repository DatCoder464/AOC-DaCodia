import java.util.Scanner;
import java.io.File;

public class Day2 {
    public static void main(String[] args) throws Exception{
        File file = new File("input2.txt");
        Scanner sc = new Scanner(file);
        String str = sc.next();
        int[] arr = new int[6];
        for(int i = 0; i < str.length(); i++) {
            arr["roygbv".indexOf(str.charAt(i))]++;
        }
        sc.close();

        int pos = 1;
        int sum = 0;
        for(int i = 0; i < str.length(); i++) {
            int k = 1;
            for(int j = 1; j < 7; j++) {
                if(arr[k - 1] == 0) {
                    k = j;
                } else if(dist(pos, k) < dist(pos, j) && arr[j - 1] > 0) {
                    k = j;
                }
            }
            if(arr[k - 1] == 0) {
                return;
            } else {
                arr[k - 1]--;
                sum += dist(pos, k);
                pos = k;
            }
        }
        System.out.println(sum);
    }

    public static int dist(int a, int b) {
        int c = a;
        if(c >= b) {
            c -= 6;
        }
        return b - c;
    }
}