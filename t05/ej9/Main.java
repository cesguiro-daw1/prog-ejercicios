import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static List<String> leerDocumento(String fichero) throws LecturaDocumentoException {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                lineas.add(linea);
            }
        } catch (IOException e) {
            throw new LecturaDocumentoException("No se puede leer el documento " + fichero, e);
        }
        return lineas;
    }

    static void probar(String fichero) {
        try {
            for (String linea : leerDocumento(fichero)) {
                IO.println(linea);
            }
        } catch (LecturaDocumentoException e) {
            IO.println(e.getMessage());
            IO.println("Causa: " + e.getCause().getClass().getSimpleName());
        }
    }

    static void main() {
        probar("documento.txt");
        probar("documento-inexistente.txt");
    }
}
