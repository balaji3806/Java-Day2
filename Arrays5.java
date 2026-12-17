package DAY2;

import java.util.Arrays;

class Main {
    public static void main(String[] args) {

        String[] workerIds = new String[5];

        Arrays.setAll(workerIds, i -> "worker-" + i);

        System.out.println(Arrays.toString(workerIds));
    }
}
