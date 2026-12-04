import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;

public class Day4 {
    public static void main(String[] args) throws Exception {
        File file = new File("input4.txt");
        Scanner sc = new Scanner(file);
        StringBuilder sb = new StringBuilder();
        while(sc.hasNextLine()) {
            sb.append(sc.nextLine());
        }

        final String str = sb.toString();

        barcode(str);
    }

    public static void part1() throws Exception  {
        // File file = new File("input4.txt");
        // Scanner sc = new Scanner(file);

        // int sum = 0;
        // while(sc.hasNextLine()) {
        //     String str = sc.nextLine();
        //     int result = barcode(str);
        //     // System.out.println(result);
        //     if(result == -1) {
        //         System.out.println(str);
        //     }
        //     sum += result;
        // }

        // System.out.println(sum);
    }

    public static int barcode(String code) {
        for(int i = 1; i < code.length(); i++) {
            List<String> chunks = new ArrayList();
            for(int j = i; j < code.length(); j += i) {
                chunks.add(code.substring(j - i, j));
            }
            if(code.length() % i == 0) {
                chunks.add(code.substring(code.length() - i));
            } else {
                String fin = code.substring(code.length() - (code.length() % i));
                fin += "?".repeat(i - fin.length());
                chunks.add(fin);
            }

            String sum = chunks.get(0);

            for(int j = 1; j < chunks.size(); j++) {
                sum = add(sum, chunks.get(j));
                if(sum.equals("E")) {
                    break;
                }
            }
            if(!sum.equals("E")) {
                System.out.println(sum.length());
            }
        }
        return -1;
    }

    public static String add(String A, String B) {
        // System.out.println();
        // System.out.println(A);
        // System.out.println(B);
        if(A.length() != B.length()) {
            return "E";
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < A.length(); i++) {
            char a = A.charAt(i);
            char b = B.charAt(i);
            if(a == b) {
                sb.append(a);
            } else if(a == '?') {
                sb.append(b);
            } else if(b == '?') {
                sb.append(a);
            } else {
                return "E";
            }
        } 
        return sb.toString();
    }

    public static boolean test(String code, String instructions) {
        String printed = instructions.repeat((code.length() / instructions.length()) + 1).substring(0, code.length());
        for(int i = 0; i < code.length(); i++) {
            if(code.charAt(i) != '?' && code.charAt(i) != printed.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static String increment(String str) {
        StringBuilder sb = new StringBuilder(str);
        for(int i = 0; i <= str.length(); i++) {
            if(i == str.length()) {
                sb.append("r");
                System.out.println(sb.length());
            } else {
                int c = "roygbv".indexOf(sb.charAt(i));
                sb.setCharAt(i, "roygbv".charAt((c + 1) % 6));
                if(c != 5) {
                    break;
                }
            }
        }
        return sb.toString();
    }
}
