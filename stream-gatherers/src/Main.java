import java.util.List;
import java.util.Optional;
import java.util.stream.Gatherers;

public class Main {
    public static void main(String[] args) {

        // 10 days of temperatures (°C)
        List<Integer> temperaturesInCelsius = List.of(21, 24, 27, 29, 28, 26, 30, 31, 33, 32);

        // Last non-overlapping 5-day window
        Optional<List<Integer>> last5DaysOpt = temperaturesInCelsius
                .stream()
                .gather(Gatherers.windowFixed(5))  // split it into groups of 5 consecutive days (windows)
                .reduce((prev, curr) -> curr); // keep the last window


        // We know there are 10 values → window exists
        List<Integer> last5Days = last5DaysOpt.get();
        System.out.println("Last 5 days: " + last5Days);

        // Max/Min within last 5 days
        int highestLast5 = last5Days.stream().reduce(Integer.MIN_VALUE, (a, b) -> a > b ? a : b);
        int lowestLast5  = last5Days.stream().reduce(Integer.MAX_VALUE, (a, b) -> a < b ? a : b);

        System.out.println("Highest (last 5 days): " + highestLast5);
        System.out.println("Lowest  (last 5 days): " + lowestLast5);
    }
}