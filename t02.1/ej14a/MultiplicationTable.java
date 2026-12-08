public class MultiplicationTable {

    static void main() {
        int number = Integer.parseInt(IO.readln("Escribe un número: "));

        for (int i = 1; i <= 10; i++) {
            IO.println(number + " * " + i + " = " + (number * i));
        }
    }
}
