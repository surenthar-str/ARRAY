import java.util.Arrays;

public class Main {
    static int firstDiffIndex(byte[] primary, byte[] replica) {
        // Returns -1 if equal; if one is a prefix, returns shorter array length.
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {
        byte[] primary = {10, 20, 30, 40};
        byte[] replica = {10, 20, 35, 40};
        System.out.println("First difference index: " +
                firstDiffIndex(primary, replica));

        byte[] a = {10, 20};
        byte[] b = {10, 20, 30};
        System.out.println("Prefix difference: " + firstDiffIndex(a, b));
    }
}
