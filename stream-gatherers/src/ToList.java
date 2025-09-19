import java.util.List;

public class ToList {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(4, 56, 7, 5, 12, 78, 9);

        // Filter even numbers and collect them into a list
        List<Integer> evenNumbers = numbers.stream()
                .filter(number -> number % 2 == 0)
                .toList();

        System.out.println(evenNumbers);
    }
}
