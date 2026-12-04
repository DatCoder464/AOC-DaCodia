import java.util.Scanner;
import java.io.File;

public class Day1 {
    public static void main(String[] args) throws Exception {
        File file = new File("input1.txt");
        Scanner sc = new Scanner(file);
        int[] arr = new int[1000];
        while (sc.hasNextLine()) {
            int num = sc.nextInt();
            arr[num]++;
        }

        int[] top = { 998, 998, 998 };
        for (int i = 0; i < 1000; i++) {
            if(arr[i] > 0 && arr[i] < arr[top[2]]) {
                top[2] = i;
                if(arr[top[2]] < arr[top[1]]) {
                    int temp = top[1];
                    top[1] = top[2];
                    top[2] = temp;
                    if(arr[top[1]] < arr[top[0]]) {
                        temp = top[0];
                        top[0] = top[1];
                        top[1] = temp;
                    }
                }
            }
        }

        System.out.println(top[0] * top[1] * top[2]);
    }
}