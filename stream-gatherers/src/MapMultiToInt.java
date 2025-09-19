import java.util.List;

public class MapMultiToInt {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2, 5, 10);

        numbers.stream()
                .mapMultiToInt((n, consumer) -> {
                    consumer.accept(n);      // original value
                    consumer.accept(n * 2);  // doubled value
                })
                .forEach(d -> System.out.println(d));
    }
}
