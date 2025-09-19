import java.util.List;

public class MapMulti {
    public static void main(String[] args) {

        List<String> names = List.of("Harsh", "Navin", "Kiran");

        names.stream()
                .mapMulti((s, c)->{
                    c.accept(s.toUpperCase());
                    c.accept(s.toLowerCase());
                })
                .forEach(s -> System.out.println(s));
    }
}
