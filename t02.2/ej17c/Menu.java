public class Menu {

    static int option;

    static void main() {
        do {
            showMenu();
            option = Integer.parseInt(IO.readln("Opción: "));
            showChoice();
        } while (option != 0);
    }

    static void showMenu() {
        IO.println("1.- Opción A");
        IO.println("2.- Opción B");
        IO.println("3.- Opción C");
        IO.println("0.- Salir");
        IO.println("--------------------");
    }

    static void showChoice() {
        switch (option) {
            case 1 -> IO.println("Ha elegido la Opción A");
            case 2 -> IO.println("Ha elegido la Opción B");
            case 3 -> IO.println("Ha elegido la Opción C");
            case 0 -> IO.println("Hasta pronto");
            default -> IO.println("Opción no válida");
        }
    }
}
