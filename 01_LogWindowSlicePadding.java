import java.util.Arrays;

public class Main {
    static double[] extractWindow(double[] samples, int start, int end) {
        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Invalid range");
        }
        if (end < 0) {
            throw new IllegalArgumentException("End must not be negative");
        }
        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {
        double[] samples = {10.5, 20.5, 30.5, 40.5};
        System.out.println(Arrays.toString(extractWindow(samples, 1, 6)));
    }
}
