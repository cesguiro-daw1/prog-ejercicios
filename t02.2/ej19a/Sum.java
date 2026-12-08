public class Sum {

    static void main() {
        IO.println(sum(1, 2, 3, 4, 5));
        IO.println(sum(10, 20));
        IO.println(sum());
    }

    static int sum(int... numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }
}
