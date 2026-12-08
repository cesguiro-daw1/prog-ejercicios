import java.util.List;
import java.util.Locale;

public class Prefix {

    static long countStartingWith(List<String> words, String prefix) {
        String normalized = prefix.toLowerCase(Locale.ROOT);

        return words.stream()
                .filter(word -> word.toLowerCase(Locale.ROOT).startsWith(normalized))
                .count();
    }

    static void main() {
        IO.println(countStartingWith(List.of("Casa", "cama", "perro"), "CA"));
        IO.println(countStartingWith(List.of(), "ca"));
    }
}
