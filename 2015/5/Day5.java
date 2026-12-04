import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;

public class Day5 {
  public static void main(String[] args) throws Exception {
    File file = new File("input5.txt");
    Scanner sc = new Scanner(file);
    int count = 0;
    while(sc.hasNextLine()) {
      String line = sc.nextLine();
      char old = '_';
      char last = '_';
      ArrayList<String> list = new ArrayList<>();
      boolean ruleA = false, ruleB = false;
      for(int i = 0; i < line.length(); i++) {
        char c = line.charAt(i);
        if(c == old) {
          ruleB = true;
        }
        int index = list.indexOf("%c%c".formatted(last, c));
        if(index < list.size() - 1 && index > -1) {
          ruleA = true;
        }
        list.add("%c%c".formatted(last, c));
        old = last;
        last = c;
      }

      if(ruleA && ruleB) {
        System.out.println(line);
        count++;
      }
    }
    System.out.println(count);
  }
}

