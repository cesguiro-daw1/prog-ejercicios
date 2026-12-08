public class Menu {

    static void main() {
        showMenu();
        int option = Integer.parseInt(IO.readln("Opción: "));
        showChoice(option);
    }

    static void showMenu() {
        IO.println("1.- Opción A");
        IO.println("2.- Opción B");
        IO.println("3.- Opción C");
        IO.println("--------------------");
    }

    static void showChoice(int option) {
        switch (option) {
            case 1 -> IO.println("Ha elegido la Opción A");
            case 2 -> IO.println("Ha elegido la Opción B");
            case 3 -> IO.println("Ha elegido la Opción C");
            default -> IO.println("Opción no válida");
        }
    }
}
