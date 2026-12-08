public class Main {

    static int dividir(String primero, String segundo) {
        int dividendo = Integer.parseInt(primero);
        int divisor = Integer.parseInt(segundo);

        if (dividendo < 0) {
            throw new IllegalArgumentException("El primer número no puede ser negativo");
        }
        return dividendo / divisor;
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
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        } finally {
            IO.println("Operación terminada");
        }
    }
}
