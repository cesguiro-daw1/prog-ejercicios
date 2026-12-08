public class Factorial {

    static void main() {
        int number = Integer.parseInt(IO.readln("Número: "));
        long factorial = 1;

        for (int i = 2; i <= number; i++) {
            factorial *= i;
        }

        IO.println(number + "! = " + factorial);
    }
}
