public class Main {

    static int calcularTotal(int precioEnCentimos, int unidades) {
        return Math.multiplyExact(precioEnCentimos, unidades);
    }

    static void main() {
        mostrarTotal(250, 3);
        mostrarTotal(0, 10);
        mostrarTotal(2000000000, 2);
    }

    static void mostrarTotal(int precioEnCentimos, int unidades) {
        try {
            IO.println("Total: " + calcularTotal(precioEnCentimos, unidades) + " céntimos");
        } catch (ArithmeticException e) {
            IO.println("El total es demasiado grande (desbordamiento)");
        }
    }
}
