import java.util.List;
import java.util.stream.IntStream;

public class WithoutStreamGatherersTemperature {
    public static void main(String[] args) {
        List<Integer> temps = List.of(33, 31, 29, 28, 21, 24, 26, 29, 31, 30, 27, 25, 24, 22, 21);

        IntStream.range(0, Math.max(0, temps.size() - 3))         // start index of each 4-day run
                .filter(i -> temps.get(i)< temps.get(i+1)    // strictly increasing
                        && temps.get(i+1) < temps.get(i+2)
                        && temps.get(i+2) < temps.get(i+3))
                .mapToObj(i -> temps.subList(i, i + 4))          // build that 4-day list
                .findFirst()                                      // only one list
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("No 4-day increasing run found.")
                );
    }
}