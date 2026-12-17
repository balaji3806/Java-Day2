package DAY2;



import java.util.Arrays;

class Arrays6 {
    public static void main(String[] args) {

        Object[][] a = {
            {"John", 20},
            {"Ram", 21}
        };

        Object[][] b = {
            {"John", 20},
            {"Ram", 21}
        };

        // Step 1: Compare both arrays
        System.out.println(Arrays.deepEquals(a, b));

        // Step 2: Calculate hash values
        int hash1 = Arrays.deepHashCode(a);
        int hash2 = Arrays.deepHashCode(b);

        System.out.println(hash1);
        System.out.println(hash2);

        // Step 3: Compare hash values
        System.out.println(hash1 == hash2);
    }
}

