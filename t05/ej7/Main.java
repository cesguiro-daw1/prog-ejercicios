import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main() {
        probar("correcto.txt");
        probar("fallo.txt");
    }

    static void probar(String fichero) {
        List<String> eventos = new ArrayList<>();

        try (LectorFichero lector = new LectorFichero(fichero, eventos)) {
            String linea;
            while ((linea = lector.leerLinea()) != null) {
                eventos.add(linea);
            }
        } catch (IOException e) {
            eventos.add("Error de lectura: " + e.getMessage());
        }

        IO.println(fichero + ": " + eventos);
    }
}
