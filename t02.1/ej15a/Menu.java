public class Menu {

    static void main() {
        IO.println("1.- Opción A");
        IO.println("2.- Opción B");
        IO.println("3.- Opción C");
        IO.println("--------------------");
        int option = Integer.parseInt(IO.readln("Opción: "));

        switch (option) {
            case 1 -> IO.println("Ha elegido la Opción A");
            case 2 -> IO.println("Ha elegido la Opción B");
            case 3 -> IO.println("Ha elegido la Opción C");
            default -> IO.println("Opción no válida");
        }
    }
}
