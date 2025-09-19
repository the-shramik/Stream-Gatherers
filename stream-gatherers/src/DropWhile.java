import java.util.List;

public class DropWhile {

    public static void main(String[] args) {

        List<String> students = List.of("Late1", "Late2", "OnTime1", "OnTime2", "Late3", "OnTime3");

        students.stream()
                .dropWhile(s -> s.startsWith("Late"))
                .forEach(s-> System.out.println(s));

    }
}
