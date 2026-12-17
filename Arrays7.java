package DAY2;


import java.util.Arrays;

class Arrays7 {
    public static void main(String[] args) {

        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        int result1 = Arrays.compareUnsigned(a, b);
        int result2 = Arrays.compareUnsigned(a, c);

        if (result1 > 0) {
            System.out.println("200 is greater than 50");
        }

        if (result2 > 0) {
            System.out.println("200 is greater than 127");
        }
    }
}

