public class Greater {

    static void main() {
        int first = Integer.parseInt(IO.readln("Primer número: "));
        int second = Integer.parseInt(IO.readln("Segundo número: "));

        IO.println("El mayor es " + greater(first, second));
    }

    static int greater(int first, int second) {
        return first > second ? first : second;
    }
}
