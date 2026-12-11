import java.util.Scanner;
import java.io.File;

public class Day9 {
    public static void main(String[] args) throws Exception {
        File file = new File("input9.txt");
        Scanner sc = new Scanner(file);
        Wire[][] arr = new Wire[140][140];
        int x = 0;
        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            int y = 0;
            for(char c : line.toCharArray()) {
                switch (c) {
                    case '|':
                        arr[x][y] = Wire.V;
                        break;
                    case '-':
                        arr[x][y] = Wire.H;
                        break;
                    case 'F':
                        arr[x][y] = Wire.UR;
                        break;
                    case 'L':
                        arr[x][y] = Wire.DR;
                        break;
                    case '7':
                        arr[x][y] = Wire.UL;
                        break;
                    case 'J':
                        arr[x][y] = Wire.DL;
                        break;
                    case '#':
                        arr[x][y] = Wire.N;
                        break;
                    default:
                        arr[x][y] = Wire.WILD;
                        break;
                }
                y++;
            }
            x++;
        }

        for(x = 0; x < 140; x++) {
            for(int y = 0; y < 140; y++) {
                if(Wire.WILD) {
                    Wire up = y < 139 ? arr[x][y + 1] : Wire.N;
                    Wire down = y > 0 ? arr[x][y - 1] : Wire.N;
                    Wire right = x < 139 ? arr[x + 1][y] : Wire.N;
                    Wire left = x > 0 ? arr[x - 1][y] : Wire.N;
                }
            }
        }
    }
}


private static enum Wire {
    WILD,
    N,
    H,
    V,
    DR,
    UR,
    DL,
    UL
}