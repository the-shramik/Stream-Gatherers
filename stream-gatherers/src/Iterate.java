import java.util.stream.Stream;

public class Iterate {
    public static void main(String[] args) {

        Stream.iterate(1, n ->  n <= 7, n -> n+1)
                .forEach(n -> System.out.println(n));
    }
}
