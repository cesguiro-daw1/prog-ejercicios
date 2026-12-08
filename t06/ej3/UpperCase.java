import java.util.List;

public class UpperCase {

    static List<String> toUpperCase(List<String> words) {
        return words.stream()
                .map(String::toUpperCase)
                .toList();
    }

    static void main() {
        IO.println(toUpperCase(List.of("java", "stream")));
        IO.println(toUpperCase(List.of()));
    }
}
