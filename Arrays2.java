package DAY2;



import java.util.Arrays;

class Arrays2{
    public static void main(String[] args) {

        String[] players = {"John", "Alex", "Bob", "Alice"};
        int[] scores = {80, 90, 80, 90};

        Integer[] index = {0, 1, 2, 3};

        Arrays.sort(index, (a, b) -> {
            if (scores[a] != scores[b]) {
                return scores[b] - scores[a];
            }
            return players[a].compareToIgnoreCase(players[b]);
        });

        for (int i : index) {
            System.out.println(players[i] + " " + scores[i]);
        }
    }
}
