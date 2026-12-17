package DAY2;
import java.util.Arrays;

class Arrays1 {
    public static void main(String[] args) {

        double[] samples = {10.5, 20.5, 30.5, 40.5, 50.5};

        int start = 2;
        int end = 7;

        if (start < 0 || start > end) {
            System.out.println("Invalid range");
        } 
        else {
            double[] result = Arrays.copyOfRange(samples, start, end);

            System.out.println(Arrays.toString(result));
        }
    }
}

