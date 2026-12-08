public class EvenNumbers {

    static void main() {
        int n = Integer.parseInt(IO.readln("Escribe un número: "));

        for (int number = 1; number <= n; number++) {
            if (number % 2 != 0) {
                continue;
            }
            // La coma va delante de todos menos del primero (el 2).
            if (number > 2) {
                IO.print(", ");
            }
            IO.print(number);
        }
        IO.println();
    }
}
