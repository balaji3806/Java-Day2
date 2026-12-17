package DAY2;

import java.util.Arrays;

class Arrays4 {
    public static void main(String[] args) {

        double initialCapital = 1000;

        double[] factors = {1.01, 0.99, 1.02};

        Arrays.parallelPrefix(factors, (a, b) -> a * b);

        for (int i = 0; i < factors.length; i++) {
            factors[i] = factors[i] * initialCapital;
        }

        System.out.println(Arrays.toString(factors));
    }
}
