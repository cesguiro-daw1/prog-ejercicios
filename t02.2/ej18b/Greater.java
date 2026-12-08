public class Greater {

    static void main() {
        int first = Integer.parseInt(IO.readln("Primer número: "));
        int second = Integer.parseInt(IO.readln("Segundo número: "));

        IO.println("Resultado: " + compare(first, second));
    }

    static int compare(int first, int second) {
        if (first > second) {
            return 1;
        }
        if (second > first) {
            return -1;
        }
        return 0;
    }
}
