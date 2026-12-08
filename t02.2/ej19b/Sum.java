public class Sum {

    static void main() {
        IO.println(sumOdd(1, 2, 3, 4, 5));
        IO.println(sumOdd(10, 20));
        IO.println(sumOdd());
    }

    static int sumOdd(int... numbers) {
        int total = 0;
        for (int number : numbers) {
            // != 0 y no == 1: el resto de un impar negativo es -1.
            if (number % 2 != 0) {
                total += number;
            }
        }
        return total;
    }
}
