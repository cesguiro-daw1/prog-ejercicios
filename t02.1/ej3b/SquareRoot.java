public class SquareRoot {

    static void main() {
        double number = Double.parseDouble(IO.readln("Número: "));

        IO.println("Raíz cuadrada: " + String.format("%.3f", Math.sqrt(number)));
    }
}
