import java.util.Arrays;
import java.util.Scanner;
import java.io.File;

public class Day2 {
  public static void main(String[] args) throws Exception {
      String[] arr1 = "2x3x4".split("x");
      System.out.println(calculate(Integer.valueOf(arr1[0]), Integer.valueOf(arr1[1]), Integer.valueOf(arr1[2])));
      String[] arr2 = "1x1x10".split("x");
      System.out.println(calculate(Integer.valueOf(arr2[0]), Integer.valueOf(arr2[1]), Integer.valueOf(arr2[2])));
      File file = new File("input2.txt");
      Scanner sc = new Scanner(file);
      int sum = 0;
      while(sc.hasNextLine()) {
        String line = sc.nextLine();
        String[] arr = line.split("x");
        sum += calculate(Integer.valueOf(arr[0]), Integer.valueOf(arr[1]), Integer.valueOf(arr[2]));
      }
      System.out.println(sum);
  }

  public static int calculate1(int x, int y, int z) {
    return 2*(x*y + x*z + y*z) + Math.min(Math.min(x*y, x*z), y*z);
  }

  public static int calculate(int x, int y, int z) {
    return 2*(x + y + z - Math.max(Math.max(x, y), z)) + x*y*z;
  }
}

