import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.io.File;

public class Day6 {
    public static Light[][] arr;
    public static void main(String[] args) throws Exception {
        File file = new File("input6.txt");
        Scanner sc = new Scanner(file);

        HashMap<Integer, Light> unique = new HashMap<>();

        while(sc.hasNextLine()) {
            String[] line = sc.nextLine().split("-");
            int i1 = Integer.valueOf(line[0]);
            Light l1;
            if(unique.containsKey(i1)) {
                l1 = unique.get(i1);
            } else {
                l1 = new Light(i1);
                unique.put(i1, l1);
            }
            String[] other = line[1].split(",");
            for (String s1 : other) {
                int i2 = Integer.valueOf(s1);
                Light l2;
                if(unique.containsKey(i2)) {
                    l2 = unique.get(i2);
                } else {
                    l2 = new Light(i2);
                    unique.put(i2, l2);
                }
                l1.add(l2);
            }
        }
        int size = (int) Math.sqrt((double) unique.size());
        arr = new Light[size][size];

        Light corner = null;

        for (Light entry : unique.values()) {
            if(entry.connections == 2) {
                corner = entry;
                break;
            }
        }

        arr[0][0] = corner;

        fillX(corner.others[0], corner, 0);
        fillY(corner.others[1], corner, 0);

        Light a = null, b = null, c = null, d = null;
        int ax = 0, ay = 0, bx = 0, by = 0, cx = 0, cy = 0, dx = 0, dy = 0;

        for(int x = 1; x < 41; x++) {
            for(int y = 1; y < 41; y++) {
                Light l1 = arr[x - 1][y - 1];
                Light l2 = arr[x - 1][y];
                Light l3 = arr[x][y - 1];

                for (Light l4 : l2.others) {
                    if(l4 != null) {
                        for (Light l5 : l3.others) {
                            if(l5 != null && l4.id == l5.id && l4.id != l1.id) {
                                arr[x][y] = l4;
                                if(l4.id == 1) {
                                    a = l4;
                                    ax = x;
                                    ay = y;
                                    System.out.println(l4.id + ": " + x + ", " + y);
                                }
                                if(l4.id == 2) {
                                    b = l4;
                                    bx = x;
                                    by = y;
                                    System.out.println(l4.id + ": " + x + ", " + y);
                                }
                                if(l4.id == 3) {
                                    c = l4;
                                    cx = x;
                                    cy = y;
                                    System.out.println(l4.id + ": " + x + ", " + y);
                                }
                                if(l4.id == 2026) {
                                    d = l4;
                                    dx = x;
                                    dy = y;
                                    System.out.println(l4.id + ": " + x + ", " + y);
                                }
                            }
                        }
                    }
                }
            }
        }

        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if(arr[y][x] != null) {
                    System.out.printf("%4d ", arr[y][x].id);
                } else {
                    System.out.printf("%4d ", 0);
                }
            }
            System.out.println();
        }

        System.out.println(arr[20][20]);

        //the rest of this was tested/solved in desmos

        double mx = ((double) (ax + bx + cx)) / 3.0;
        double my = ((double) (ay + by + cy)) / 3.0;

        // A 47,30.
        // B 29,59.
        // C 56,35.

        double Mx = (47.0 + 29.0 + 56.0) / 3.0;
        double My = (30.0 + 59.0 + 35.0) / 3.0;

        double dmx = dx - mx;
        double dmy = dy - my;

        double Dx = Mx - dmy;
        double Dy = My - dmx;
        System.out.printf("2026 should be at: %d, %d\n", (int) Dx, (int) Dy);
    }

    public static void fillX(Light last, Light current, int h) {
        int index = 1;
        int fail = 0;
        do {
            for (Light light : current.others) {
                if(light != null && light.connections == 3 && last.id != light.id) {
                    arr[index][h] = light;
                    last = current;
                    current = light;
                    index++;
                    break;
                }
            }
            fail++;
        } while(fail <= 41);

        for (Light light : current.others) {
            if(light != null && light.connections == 2 && last.id != light.id) {
                arr[index][h] = light;
                last = current;
                current = light;
                index++;
                break;
            }
        }
    }

    public static void fillY(Light last, Light current, int w) {
        int index = 1;
        int fail = 0;
        do {
            for (Light light : current.others) {
                if(light != null && light.connections == 3 && last.id != light.id) {
                    arr[w][index] = light;
                    last = current;
                    current = light;
                    index++;
                    break;
                }
            }
            fail++;
        } while(fail <= 41);

        for (Light light : current.others) {
            if(light != null && light.connections == 2 && last.id != light.id) {
                arr[w][index] = light;
                last = current;
                current = light;
                index++;
                break;
            }
        }
    }

    private static class Light {

        public int id;
        public int connections;
        public Light[] others;

        public Light(int pId) {
            id = pId;
            connections = 0;
            others = new Light[4];
        }

        public void add(Light other) {
            others[connections++] = other;
            other.addDirect(this);
        }


        public void addDirect(Light other) {
            others[connections++] = other;
        }

        public String toString() {
            return id + " ";
        }
    }
}
