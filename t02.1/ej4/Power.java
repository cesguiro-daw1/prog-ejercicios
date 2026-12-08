public class Power {

    static void main() {
        int base = Integer.parseInt(IO.readln("Base: "));
        int exponent = Integer.parseInt(IO.readln("Exponente: "));

        IO.println("Resultado: " + String.format("%.2f", Math.pow(base, exponent)));
    }
}
