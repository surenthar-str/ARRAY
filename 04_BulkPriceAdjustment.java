import java.util.Arrays;

public class Main {
    static double[] computeDailyBalances(double initialCapital, double[] factors) {
        double[] balances = factors.clone();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);
        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        boolean valid = Arrays.stream(balances).allMatch(Double::isFinite);
        if (!valid) {
            throw new ArithmeticException("Non-finite balance detected");
        }
        return balances;
    }

    public static void main(String[] args) {
        double[] factors = {1.01, 0.99, 1.02};
        System.out.println(Arrays.toString(
                computeDailyBalances(1000.0, factors)));
    }
}
