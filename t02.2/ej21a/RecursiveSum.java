public class RecursiveSum {

    static void main() {
        int number = Integer.parseInt(IO.readln("Número (mayor que 0): "));

        IO.println("Suma: " + sum(number));
    }

    static int sum(int number) {
        if (number == 1) {
            return 1;
        }
        return number + sum(number - 1);
    }
}
