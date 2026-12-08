public class Calculator {

    static void main() {
        int first = Integer.parseInt(IO.readln("Primer número: "));
        int second = Integer.parseInt(IO.readln("Segundo número: "));

        IO.println("Suma: " + add(first, second));
        IO.println("Resta: " + subtract(first, second));
        IO.println("Multiplicación: " + multiply(first, second));
        IO.println("División: " + divide(first, second));
    }

    static int add(int first, int second) {
        return first + second;
    }

    static int subtract(int first, int second) {
        return first - second;
    }

    static int multiply(int first, int second) {
        return first * second;
    }

    static float divide(int first, int second) {
        return (float) first / second;
    }
}
