import java.util.List;
import java.util.stream.Gatherers;

public class StreamGatherersTemperature {
    public static void main(String[] args) {
        // 15 days; a clear 4-day increasing run sits in the middle
        List<Integer> temps = List.of(
                33, 31, 29, 28, 21, 24, 26, 29, 31, 30, 27, 25, 24, 22, 21
        );

        temps.stream()
                .gather(Gatherers.windowSliding(4))// 4-day windows
                .filter(w -> w.get(0) < w.get(1)
                        && w.get(1) < w.get(2)
                        && w.get(2) < w.get(3))       // strictly increasing
                .findFirst()                             // only the first match
                .ifPresent(System.out::println);         // print just that list
    }
}


