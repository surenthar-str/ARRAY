import java.util.Arrays;

public class Main {
    static int findOrInsertionSlot(long[] timestamps,
                                   int fromIndex, int toIndex,
                                   long targetKey) {
        int result = Arrays.binarySearch(
                timestamps, fromIndex, toIndex, targetKey);
        return result >= 0 ? result : -result - 1;
    }

    public static void main(String[] args) {
        long[] timestamps = {100, 200, 300, 400, 500, 600};
        System.out.println("Existing index: " +
                findOrInsertionSlot(timestamps, 1, 5, 300));
        System.out.println("Insertion index: " +
                findOrInsertionSlot(timestamps, 1, 5, 350));
    }
}
