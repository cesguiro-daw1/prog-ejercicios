public class Main {

    static String procesarOrden(String orden) {
        return obtenerEstado(orden);
    }

    static String obtenerEstado(String orden) {
        return switch (orden) {
            case "encender" -> "encendida";
            case "apagar" -> "apagada";
            default -> throw new IllegalArgumentException("Orden no reconocida: " + orden);
        };
    }

    static void main() {
        String orden = IO.readln("Orden: ");

        try {
            IO.println("Estado: " + procesarOrden(orden));
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        } finally {
            IO.println("Orden procesada");
        }
    }
}
