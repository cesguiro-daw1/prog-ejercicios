import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    // Variante 1: el método captura el error y avisa devolviendo null. Quien llama tiene que
    // acordarse de comprobarlo (el compilador no le obliga) y no sabe por qué ha fallado.
    static List<String> leerLineas(String fichero) {
        try {
            return leerLineasOFallar(fichero);
        } catch (IOException e) {
            return null;
        }
    }

    // Variante 2: la excepción se propaga. El compilador obliga a quien llama a tratarla y le
    // llega la causa del error.
    static List<String> leerLineasOFallar(String fichero) throws IOException {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                lineas.add(linea);
            }
        }
        return lineas;
    }

    static void probarPrimeraVariante(String fichero) {
        List<String> lineas = leerLineas(fichero);
        if (lineas == null) {
            IO.println("Error al leer " + fichero);
        } else {
            mostrar(lineas);
        }
    }

    static void probarSegundaVariante(String fichero) {
        try {
            mostrar(leerLineasOFallar(fichero));
        } catch (IOException e) {
            IO.println("Error al leer " + fichero + ": " + e.getMessage());
        }
    }

    static void mostrar(List<String> lineas) {
        for (String linea : lineas) {
            IO.println(linea);
        }
    }

    static void main() {
        probarPrimeraVariante("notas.txt");
        probarPrimeraVariante("no-existe.txt");
        probarSegundaVariante("notas.txt");
        probarSegundaVariante("no-existe.txt");
    }
}
