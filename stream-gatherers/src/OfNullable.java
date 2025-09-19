import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class OfNullable {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Harsh", null, "Navin", null, "Kiran");

        // Use ofNullable to safely ignore null values
        List<String> validNames = names.stream()
                .flatMap(name -> Stream.ofNullable(name))
                .toList();

        System.out.println(validNames);
    }
}
