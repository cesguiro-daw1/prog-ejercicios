public class Areas {

    static void main() {
        IO.println("1.- Área de un cuadrado");
        IO.println("2.- Área de un triángulo");
        int option = Integer.parseInt(IO.readln("Opción: "));

        switch (option) {
            case 1 -> {
                double side = Double.parseDouble(IO.readln("Lado: "));
                IO.println("Área: " + area(side));
            }
            case 2 -> {
                double base = Double.parseDouble(IO.readln("Base: "));
                double height = Double.parseDouble(IO.readln("Altura: "));
                IO.println("Área: " + area(base, height));
            }
            default -> IO.println("Opción no válida");
        }
    }

    static double area(double side) {
        return side * side;
    }

    static double area(double base, double height) {
        return base * height / 2;
    }
}
