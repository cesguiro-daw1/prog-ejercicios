public class EvenNumbers {

    static void main() {
        int n = Integer.parseInt(IO.readln("Escribe un número: "));

        for (int number = 1; number <= n; number++) {
            if (number % 2 != 0) {
                continue;
            }
            IO.println(number);
        }
    }
}
