import java.util.List;
import java.util.Locale;

public class Pipeline {

    // Intermedias: filter, map, distinct y sorted. Cada una devuelve otro Stream y no se
    // ejecuta nada hasta la terminal, toList, que recorre los datos y crea la lista.
    static List<String> namesStartingWithA(List<String> names) {
        return names.stream()
                .filter(name -> name.toLowerCase(Locale.ROOT).startsWith("a"))
                .map(name -> name.toUpperCase(Locale.ROOT))
                .distinct()
                .sorted()
                .toList();
    }

    static void main() {
        IO.println(namesStartingWithA(List.of("ana", "Luis", "Alba", "ANA")));
        IO.println(namesStartingWithA(List.of()));
    }
}
