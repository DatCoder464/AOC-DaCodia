import java.util.Scanner;
import java.io.File;

public class Day1 {
  public static void main(String[] args) throws Exception {
      File file = new File("input1.txt");
      Scanner sc = new Scanner(file);
      String input = sc.nextLine();
      int count = 0;
      for (int i = 0; i < input.length(); i++) {
        char c = input.charAt(i);
        if(c =='(') {
          count++;
        } else {
          count--;
        }

        if(count < 0) {
          System.out.println(i);
          return;
        }
      }
  }
}

