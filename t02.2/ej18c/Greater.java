public class Greater {

    static int first;
    static int second;

    static void main() {
        first = Integer.parseInt(IO.readln("Primer número: "));
        second = Integer.parseInt(IO.readln("Segundo número: "));

        IO.println("Resultado: " + compare());
    }

    static int compare() {
        if (first > second) {
            return 1;
        }
        if (second > first) {
            return -1;
        }
        return 0;
    }
}
