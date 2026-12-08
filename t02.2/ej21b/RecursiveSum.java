public class RecursiveSum {

    static void main() {
        int number = Integer.parseInt(IO.readln("Número: "));

        IO.println("Suma: " + sum(number));
    }

    static int sum(int number) {
        if (number == 0) {
            return 0;
        }
        if (number > 0) {
            return number + sum(number - 1);
        }
        return number + sum(number + 1);
    }
}
