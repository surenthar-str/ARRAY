import java.util.Arrays;

public class Main {
    static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {
        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        int ab = compareUnsignedHeaders(a, b);
        int ac = compareUnsignedHeaders(a, c);

        System.out.println("200 compared with 50: " + ab);
        System.out.println("200 compared with 127: " + ac);

        if (ab <= 0 || ac <= 0) {
            throw new AssertionError("Unsigned comparison failed");
        }
        System.out.println("Assertions passed");
    }
}
