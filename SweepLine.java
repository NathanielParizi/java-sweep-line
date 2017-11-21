import java.util.TreeMap;

public class SweepLine {
    // Each meeting occupies [start, end). Empty intervals use no room.
    public static int minimumRooms(int[][] meetings) {
        TreeMap<Integer, Integer> changes = new TreeMap<>();
        for (int[] meeting : meetings) {
            int start = meeting[0];
            int end = meeting[1];
            if (start > end) throw new IllegalArgumentException("Meeting ends before it starts");
            if (start == end) continue;
            changes.merge(start, 1, Integer::sum);
            changes.merge(end, -1, Integer::sum);
        }

        int occupied = 0;
        int peak = 0;
        for (int change : changes.values()) {
            occupied += change;
            peak = Math.max(peak, occupied);
        }
        return peak;
    }

    public static void main(String[] args) {
        System.out.println(minimumRooms(new int[][] {{0, 30}, {5, 10}, {15, 20}}));
        System.out.println(minimumRooms(new int[][] {{0, 10}, {10, 20}}));
    }
}
