public class RandomNumber {

    static void main() {
        int min = Integer.parseInt(IO.readln("Mínimo: "));
        int max = Integer.parseInt(IO.readln("Máximo: "));

        int number = (int) (Math.random() * (max - min + 1)) + min;

        IO.println(number);
    }
}
