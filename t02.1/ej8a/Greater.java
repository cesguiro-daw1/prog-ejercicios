public class Greater {

    static void main() {
        int first = Integer.parseInt(IO.readln("Primer número: "));
        int second = Integer.parseInt(IO.readln("Segundo número: "));

        if (first > second) {
            IO.println("El mayor es " + first);
        } else if (second > first) {
            IO.println("El mayor es " + second);
        } else {
            IO.println("Son iguales");
        }
    }
}
