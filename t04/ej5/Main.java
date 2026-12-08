import java.util.HashMap;
import java.util.Map;

public class Main {

    static void main() {
        Map<String, Integer> inventario = new HashMap<>();
        inventario.put("teclado", 10);
        inventario.put("raton", 20);
        inventario.put("monitor", 5);
        inventario.put("webcam", 8);

        vender(inventario, "teclado", 3);
        reponer(inventario, "monitor", 4);
        reponer(inventario, "altavoz", 6);

        for (Map.Entry<String, Integer> producto : inventario.entrySet()) {
            IO.println(producto.getKey() + ": " + producto.getValue());
        }
    }

    static void vender(Map<String, Integer> inventario, String producto, int cantidad) {
        if (inventario.containsKey(producto) && inventario.get(producto) >= cantidad) {
            inventario.put(producto, inventario.get(producto) - cantidad);
        } else {
            IO.println("No se puede vender " + producto);
        }
    }

    static void reponer(Map<String, Integer> inventario, String producto, int cantidad) {
        if (inventario.containsKey(producto)) {
            inventario.put(producto, inventario.get(producto) + cantidad);
        } else {
            inventario.put(producto, cantidad);
        }
    }
}
