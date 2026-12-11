import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Map.Entry;
import java.io.File;

public class Day7 {
    public static HashMap<String, ArrayList<Pose>> map = new HashMap<>();
    public static void main(String[] args) throws Exception {
        File file = new File("input7.txt");
        Scanner sc = new Scanner(file);
        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] entry = line.split(" is ");
            if(entry[1].contains("at")) {
                String[] nums = entry[1].substring(3).split(",");
                int x = Integer.valueOf(nums[0]);
                int y = Integer.valueOf(nums[1]);
                Pose pose1 = new Given(entry[0], new Coord(x, y));
                append(entry[0], pose1);
            } else if(entry[1].contains("between")) {
                String[] s1 = entry[1].substring(8).split(" and ");
                Pose pose1 = new Between(entry[0], s1[0], s1[1]);
                append(entry[0], pose1);
                Pose pose2 = new Extrapolation(s1[1], s1[0], entry[0]);
                append(s1[1], pose2);
                Pose pose3 = new Extrapolation(s1[0], s1[1], entry[0]);
                append(s1[0], pose3);
            } else if(entry[1].contains("from")) {
                String[] s1 = entry[1].split(" from ");
                String[] nums = s1[0].split(",");
                int x = Integer.valueOf(nums[0]);
                int y = Integer.valueOf(nums[1]);
                String o = s1[1];
                Pose pose1 = new Translate(entry[0], x, y, o);
                Pose pose2 = new Translate(o, -x, -y, entry[0]);
                append(entry[0], pose1);
                append(o, pose2);
            }
        }
        System.out.println(map.get("X").get(0).getCoord(0));
        // System.out.println(.getCoord(0));
    }

    public static void append(String s, Pose p) {
        if(!map.containsKey(s)) {
            map.put(s, new ArrayList<Pose>());
        }

        map.get(s).add(p);
    }

    public static Coord getCoordSafe(String o, String id, int depth) {
        try {
            Thread.yield();
            Thread.sleep(10);
        } catch(Exception e) {

        }
        for (Pose p : map.get(o)) {
            if(p.id != id) {
                System.out.println(p.id);
                System.out.println(id);
                Coord coord = p.getCoord(depth + 1);
                if(coord != null) {
                    return coord;
                }
            }
        }
        return null;
    }

    private static record Coord(int x, int y) {
        public String toString() {
            return x + "," + y;
        }
    }

    private static abstract class Pose {
        Coord coord;
        String id;
        public abstract Coord getCoord(int depth);
    }

    private static class Given extends Pose {

        public Given(String id, Coord coord) {
            this.id = id;
            this.coord = coord;
        }

        public Coord getCoord(int depth) {
            // System.out.print("\t".repeat(depth));
            System.out.println(this);
            return coord;
        }

        public String toString() {
            return id + "is at " + coord;
        }
    }

    private static class Translate extends Pose { //-126,-113 from GDDTK
        int x, y;
        String o;
        Coord coord;
        public Translate(String id, int x, int y, String o) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.o = o;
        }

        public Coord getCoord(int depth) {
            // System.out.print("\t".repeat(depth));
            if(coord == null) {
                System.out.println(this);
                Coord coord1 = getCoordSafe(o, id, depth);
                if(coord1 == null) {
                    return null;
                }
                coord = new Coord(coord1.x() + x, coord1.y() + y);
                return coord;
            } else {
                System.out.println(id + " is at " + coord);
                return coord;
            }
        }

        public String toString() {
            return "%s is %d,%d from %s".formatted(id, x, y, o);
        }
    }

    private static class Between extends Pose {//between WK and DWMPS
        String o1, o2;
        Coord coord;
        public Between(String id, String o1, String o2) {
            this.id = id;
            this.o1 = o1;
            this.o2 = o2;
        }

        public Coord getCoord(int depth) {
            // System.out.print("\t".repeat(depth));
            if(coord == null) {
                System.out.println(this);
                Coord coord1 = getCoordSafe(o1, id, depth);
                Coord coord2 = getCoordSafe(o2, id, depth);
                if(coord1 == null || coord2 == null) {
                    return null;
                }
                coord = new Coord((coord1.x() + coord2.x()) / 2, (coord1.y() + coord2.y()) / 2);
                return coord;
            } else {
                System.out.println(id + " is at " + coord);
                return coord;
            }
        }

        public String toString() {
            return "%s is between %s and %s".formatted(id, o1, o2);
        }
    }

    private static class Extrapolation extends Pose {
        String o1, o2;
        Coord coord;
        public Extrapolation(String id, String o1, String o2) {
            this.id = id;
            this.o1 = o1;
            this.o2 = o2;
        }

        public Coord getCoord(int depth) {
            // System.out.print("\t".repeat(depth));
            if(coord == null) {
                System.out.println(this);
                Coord coord1 = getCoordSafe(o1, id, depth);
                Coord coord2 = getCoordSafe(o2, id, depth);
                if(coord1 == null || coord2 == null) {
                    return null;
                }
                coord = new Coord(2 * coord2.x() - coord1.x(), 2 * coord2.y() - coord1.y());
                return coord;
            } else {
                System.out.println(id + " is at " + coord);
                return coord;
            }
        }

        public String toString() {
            return "%s is extrapolated from %s and %s as center".formatted(id, o1, o2);
        }
    }
}
