import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Main {

    static void main() {
        List<String> palabras = List.of("pera", "manzana", "kiwi", "pera", "naranja", "kiwi", "uva");
        IO.println("Lista: " + palabras);

        // HashSet elimina los repetidos y no garantiza ningún orden.
        Set<String> conjunto = new HashSet<>(palabras);
        IO.println("HashSet: " + conjunto);

        // LinkedHashSet elimina los repetidos y conserva el orden de inserción.
        Set<String> ordenado = new LinkedHashSet<>(palabras);
        IO.println("LinkedHashSet: " + ordenado);
    }
}
