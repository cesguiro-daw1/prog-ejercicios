public class Greater {

    static void main() {
        int first = Integer.parseInt(IO.readln("Primer número: "));
        int second = Integer.parseInt(IO.readln("Segundo número: "));

        int greater = first > second ? first : second;

        IO.println("El mayor es " + greater);
    }
}
