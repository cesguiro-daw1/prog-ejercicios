public class Parity {

    static void main() {
        int number = Integer.parseInt(IO.readln("Número: "));

        if (number % 2 == 0) {
            IO.println("Es par");
        } else {
            IO.println("Es impar");
        }
    }
}
