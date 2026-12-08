import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class LectorFichero implements AutoCloseable {

    private final BufferedReader lector;
    private final List<String> eventos;

    public LectorFichero(String fichero, List<String> eventos) throws IOException {
        this.lector = new BufferedReader(new FileReader(fichero));
        this.eventos = eventos;
    }

    public String leerLinea() throws IOException {
        String linea = lector.readLine();
        if (linea != null && linea.equals("FALLO")) {
            throw new IOException("Fallo simulado al leer");
        }
        return linea;
    }

    @Override
    public void close() throws IOException {
        lector.close();
        eventos.add("Recurso cerrado");
    }
}
