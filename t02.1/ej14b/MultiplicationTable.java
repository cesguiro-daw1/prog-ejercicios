public class MultiplicationTable {

    static void main() {
        int number = Integer.parseInt(IO.readln("Escribe un número: "));

        for (int i = 1; i <= 10; i++) {
            int result = number * i;
            int sum = 0;

            for (int j = 1; j <= result; j++) {
                sum += j;
            }

            IO.println(number + " * " + i + " = " + result + "  -> Suma (1.." + result + "): " + sum);
        }
    }
}
