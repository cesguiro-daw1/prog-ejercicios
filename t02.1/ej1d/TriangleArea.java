public class TriangleArea {

    static void main() {
        double base = Double.parseDouble(IO.readln("Base: "));
        double height = Double.parseDouble(IO.readln("Altura: "));

        double area = base * height / 2;

        IO.println("Área: " + area);
    }
}
