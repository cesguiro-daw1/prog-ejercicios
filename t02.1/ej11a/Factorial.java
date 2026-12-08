public class Factorial {

    static void main() {
        int number = Integer.parseInt(IO.readln("Número: "));
        long factorial = 1;
        int i = 2;

        while (i <= number) {
            factorial *= i;
            i++;
        }

        IO.println(number + "! = " + factorial);
    }
}
