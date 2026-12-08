import java.util.HashMap;
import java.util.Map;

public class Main {

    static void main() {
        String texto = "java es un lenguaje java orientado a objetos y java es popular";

        Map<String, Integer> apariciones = new HashMap<>();
        for (String palabra : texto.split(" ")) {
            if (apariciones.containsKey(palabra)) {
                apariciones.put(palabra, apariciones.get(palabra) + 1);
            } else {
                apariciones.put(palabra, 1);
            }
        }

        for (Map.Entry<String, Integer> entrada : apariciones.entrySet()) {
            IO.println(entrada.getKey() + ": " + entrada.getValue());
        }
    }
}
