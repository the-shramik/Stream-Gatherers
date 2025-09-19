import java.util.List;
import java.util.stream.Gatherers;

public class Gather {
    public static void main(String[] args) {

        //********************* fold() *****************************
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);

        nums.stream()
                .gather(Gatherers.fold(() -> 0, (sum, n) -> sum + n))
                .forEach(sum -> System.out.println(sum));


        //********************* mapConcurrent() *****************************
        List<String> words = List.of("a", "b", "c", "d");

        List<String> upperCaseWords = words.stream()
                .gather(Gatherers.mapConcurrent(2, String::toUpperCase))
                .toList();

        System.out.println(upperCaseWords);


        //********************* scan() *****************************
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        List<Integer> result = numbers.stream()
                .gather(Gatherers.scan(() -> 0, Integer::sum)).toList();

        System.out.println(result);


        //********************* windowSliding() *****************************
        List<String> names = List.of("Navin", "Alex", "Harsh", "Gaurav", "Sushil");

        names.stream()
                .gather(Gatherers.windowSliding(2))
                .forEach(s-> System.out.println(s));


        //********************* windowFixed() *****************************
        List<String> fruits = List.of("apple", "mango", "orange", "banana", "kiwi", "grape");

        fruits.stream()
                .gather(Gatherers.windowFixed(3))
                .forEach(s-> System.out.println(s));

    }
}
