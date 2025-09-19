import java.util.List;

public class MapMultiToDouble {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2, 5, 10);

        numbers.stream()
                .mapMultiToDouble((n, consumer) -> {
                    consumer.accept(n);        // original value
                    consumer.accept(n * 2.0);  // doubled value
                })
                .forEach(d -> System.out.println(d));
    }
}