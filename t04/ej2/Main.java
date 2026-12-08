import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    static List<String> invertir(List<String> lista) {
        List<String> copia = new ArrayList<>(lista);

        if (!copia.isEmpty()) {
            copia.remove(0);
        }
        if (!copia.isEmpty()) {
            copia.remove(copia.size() - 1);
        }

        copia.add(0, "INICIO");
        copia.add("FIN");

        Collections.reverse(copia);
        return copia;
    }

    static void main() {
        List<String> original = new ArrayList<>(List.of("uno", "dos", "tres", "cuatro"));

        IO.println("Resultado: " + invertir(original));
        IO.println("Original: " + original);
    }
}
