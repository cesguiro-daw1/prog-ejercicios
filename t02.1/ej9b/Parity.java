public class Parity {

    static void main() {
        int number = Integer.parseInt(IO.readln("Número: "));

        // Bastaría con number % 2 == 0, pero el ejercicio pide el ternario.
        boolean isEven = number % 2 == 0 ? true : false;

        IO.println("¿Es par? " + isEven);
    }
}
