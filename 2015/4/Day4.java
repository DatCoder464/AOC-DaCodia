import java.util.HexFormat;
import java.util.Scanner;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class Day4 {
  public static void main(String[] args) throws Exception {
    File file = new File("input4.txt");
    Scanner sc = new Scanner(file);
    String key = sc.nextLine();
    for(int i = 0; ; i++) {
      String hash = getMd5(key + i);
      String begin = hash.substring(0, 6);
      if(begin.equals("000000")) {
        System.out.println(i);
        return;
      }
    }
  }

  public static String getMd5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (Exception e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }
}

