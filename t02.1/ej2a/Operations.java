public class Operations {

    static void main() {
        float first = Float.parseFloat(IO.readln("Primer número: "));
        float second = Float.parseFloat(IO.readln("Segundo número: "));

        IO.println("Suma: " + (first + second));
        IO.println("Resta: " + (first - second));
        IO.println("Multiplicación: " + (first * second));
        IO.println("División: " + (first / second));
        IO.println("Módulo: " + (first % second));
    }
}
