public class Operations {

    static void main() {
        float first = Float.parseFloat(IO.readln("Primer número: "));
        float second = Float.parseFloat(IO.readln("Segundo número: "));

        IO.println("Suma: " + (int) (first + second));
        IO.println("Resta: " + (int) (first - second));
        IO.println("Multiplicación: " + (int) (first * second));
        IO.println("División: " + String.format("%.2f", first / second));
        IO.println("Módulo: " + (int) (first % second));
    }
}
