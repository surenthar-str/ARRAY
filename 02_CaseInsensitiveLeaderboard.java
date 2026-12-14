import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class Main {
    static void rankPlayers(String[] players, int[] scores) {
        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array sizes must match");
        }

        Integer[] indices = IntStream.range(0, players.length)
                .boxed().toArray(Integer[]::new);

        Arrays.sort(indices, Comparator
                .comparingInt((Integer i) -> scores[i]).reversed()
                .thenComparing(i -> players[i], String.CASE_INSENSITIVE_ORDER));

        String[] sortedPlayers = new String[players.length];
        for (int i = 0; i < indices.length; i++) {
            sortedPlayers[i] = players[indices[i]];
        }
        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {
        String[] players = {"Ravi", "arun", "Kumar", "Bala"};
        int[] scores = {90, 95, 90, 95};
        rankPlayers(players, scores);
        System.out.println(Arrays.toString(players));
        System.out.println(Arrays.toString(scores));
    }
}
