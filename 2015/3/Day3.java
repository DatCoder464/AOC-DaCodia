import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;

public class Day3 {
  public static void main(String[] args) throws Exception {
      File file = new File("input3.txt");
      Scanner sc = new Scanner(file);
      String input = sc.nextLine();
      int x1 = 0, y1 = 0, x2 = 0, y2 = 0;
      ArrayList<String> list = new ArrayList<>();
      list.add("0,0");
      for(int i = 0; i < input.length(); i++) {
        char c1 = input.charAt(i);
        switch(c1) {
          case '^':
            y1++;
            break;
          case '>':
            x1++;
            break;
          case '<':
            x1--;
            break;
          case 'v':
            y1--;
            break;
        }
        String pos1 = x1 + "," + y1;
        if(!list.contains(pos1)) {
          list.add(pos1);
        }
        if(++i < input.length()) {
          char c2 = input.charAt(i);
          switch(c2) {
            case '^':
              y2++;
              break;
            case '>':
              x2++;
              break;
            case '<':
              x2--;
              break;
            case 'v':
              y2--;
              break;
          }
          String pos2 = x2 + "," + y2;
          if(!list.contains(pos2)) {
            list.add(pos2);
          }
        }
      }
      System.out.println(list.size());
  }
}

