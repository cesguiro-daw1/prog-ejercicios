public class EvenNumbers {

    static void main() {
        int n = Integer.parseInt(IO.readln("Escribe un número: "));
        int number = 1;

        while (number <= n) {
            if (number % 2 == 0) {
                IO.println(number);
            }
            number++;
        }
    }
}
