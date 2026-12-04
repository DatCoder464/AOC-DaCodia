import java.util.Scanner;
import java.io.File;

public class Day7 {
  public static void main(String[] args) throws Exception {
    File file = new File("input7.txt");
    Scanner sc = new Scanner(file);
    short[] registers = new short[4096];
    while(sc.hasNextLine()) {
      String line = sc.nextLine();
      String[] s1 = line.split(" -> ");
      short r3 = encode(s1[1]);
      String[] s2 = s1[0].split(" ");
      if(s2.length == 1) {
        if(isInteger(s2[0])) {
          registers[r3] = Short.valueOf(s2[0]);
        } else {
          registers[r3] = registers[encode(s2[0])];
        }
      } else if(s2.length == 2) {
        short value;
        if(isInteger(s2[1])) {
          value = Short.valueOf(s2[1]);
        } else {
          value = registers[encode(s2[1])];
        }
        registers[r3] = (short) ~value;
      } else {
        short v1;
        if(isInteger(s2[0])) {
          v1 = Short.valueOf(s2[0]);
        } else {
          v1 = registers[encode(s2[0])];
        }
        short v2;
        if(isInteger(s2[2])) {
          v2 = Short.valueOf(s2[2]);
        } else {
          v2 = registers[encode(s2[2])];
        }
        switch(s2[1]) {
          case "AND":
            registers[r3] = (short) (v1 & v2);
            break;
          case "OR":
            registers[r3] = (short) (v1 | v2);
            break;
          case "LSHIFT":
            registers[r3] = (short) (v1 << v2);
            break;
          case "RSHIFT":
            registers[r3] = (short) (v1 >> v2);
            break;
        }
      }
    }
    for(int i = 0; i < 4096; i++) {
      System.out.println((char) (i + 97) + " : " + registers[i]);
    }
  }

  public static short encode(String code) {
    if(code.charAt(0) == 'a') {
      System.out.println(code);
    }
    if(code.length() == 1) {
      return (short) (code.charAt(0) - 97);
    } else {
      return (short) ((code.charAt(0) - 97) & ((code.charAt(1) - 97) << 6));
    }
  }


  //thank you "rocky"!
  public static boolean isInteger(String s) {
    if(s.isEmpty()) return false;
    for(int i = 0; i < s.length(); i++) {
        if(i == 0 && s.charAt(i) == '-') {
            if(s.length() == 1) return false;
            else continue;
        }
        if(Character.digit(s.charAt(i),10) < 0) return false;
    }
    return true;
}
}

