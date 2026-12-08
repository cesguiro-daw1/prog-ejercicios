public class Areas {

    static void main() {
        IO.println("Área del cuadrado: " + area(4));
        IO.println("Área del triángulo: " + area(5, 10));
    }

    static double area(double side) {
        return side * side;
    }

    static double area(double base, double height) {
        return base * height / 2;
    }
}
