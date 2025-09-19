import java.util.List;

public class MapMultiToLong {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2, 5, 10);

        numbers.stream()
                .mapMultiToLong((n, consumer) -> {
                    consumer.accept(n);                       // original value as long
                    consumer.accept(n * 1000000000L);         // scaled up value
                })
                .forEach(d -> System.out.println(d));
    }
}
