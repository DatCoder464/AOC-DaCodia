import java.util.Arrays;
import java.util.Scanner;
import java.io.File;

public class Day6 {
  public static void main(String[] args) throws Exception {
    File file = new File("input6.txt");
    Scanner sc = new Scanner(file);
    byte[][] map = new byte[1000][1000];
    while(sc.hasNextLine()) {
      String line = sc.nextLine();
      String[] s1 = line.split(" through ");
      String[] s2 = s1[0].split(" ");
      String[] nums = (s2[s2.length - 1] + "," + s1[1]).split(",");
      int command = -1;
      if(s2.length == 2) {
        command = 0;
      } else {
        if(s2[1].equals("on")) {
          command = 1;
        } else {
          command = 2;
        }
      }

      int x1 = Integer.valueOf(nums[0]);
      int y1 = Integer.valueOf(nums[1]);
      int x2 = Integer.valueOf(nums[2]);
      int y2 = Integer.valueOf(nums[3]);

      switch (command) {
        case 0:
          for(int x = x1; x <= x2; x++) {
            for(int y = y1; y <= y2; y++) {
              map[x][y] += 2;
            }
          }
          break;
        case 1:
          for(int x = x1; x <= x2; x++) {
            for(int y = y1; y <= y2; y++) {
              map[x][y]++;
            }
          }
          break;
        case 2:
          for(int x = x1; x <= x2; x++) {
            for(int y = y1; y <= y2; y++) {
              if(map[x][y] > 0) {
                map[x][y]--;
              }
            }
          }
          break;
      }
    }

    int count = 0;
    for(int x = 0; x < 1000; x++) {
      for(int y = 0; y < 1000; y++) {
        count += map[x][y];
      }
    }
    System.out.println(count);
  }
}

