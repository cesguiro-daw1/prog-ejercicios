import java.util.List;
import java.util.stream.Collectors;

public class Join {

    static String join(List<String> words) {
        return words.stream()
                .collect(Collectors.joining(","));
    }

    static void main() {
        IO.println(join(List.of("uno", "dos", "tres")));
        IO.println(join(List.of()));
    }
}
