public class Main {

    static int dividir(String primero, String segundo) {
        return Integer.parseInt(primero) / Integer.parseInt(segundo);
    }

    static void main() {
        String primero = IO.readln("Primer número: ");
        String segundo = IO.readln("Segundo número: ");

        try {
            IO.println("Resultado: " + dividir(primero, segundo));
        } catch (NumberFormatException e) {
            IO.println("Número no válido");
        } catch (ArithmeticException e) {
            IO.println("División no válida: no se puede dividir entre cero");
        }
    }
}
