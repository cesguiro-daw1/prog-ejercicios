import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {

    static void main() {
        List<String> correos = new ArrayList<>(List.of(
                "ana@correo.es",
                "spam_oferta@correo.es",
                "spam_premio@correo.es",
                "luis@correo.es",
                "eva@correo.es"));

        // Primer intento:
        //
        // for (String correo : correos) {
        //     if (correo.startsWith("spam_")) {
        //         correos.remove(correo);
        //     }
        // }
        //
        // Lanza ConcurrentModificationException: el for-each recorre la lista con un iterador
        // que detecta que la lista se ha modificado sin pasar por él.

        Iterator<String> iterador = correos.iterator();
        while (iterador.hasNext()) {
            if (iterador.next().startsWith("spam_")) {
                iterador.remove();
            }
        }

        IO.println(correos);
    }
}
