public class Color {

    static void main() {
        String color = IO.readln("Color: ").trim().toLowerCase();

        switch (color) {
            case "rojo" -> IO.println("Color de la sangre");
            case "azul" -> IO.println("Color del cielo");
            case "amarillo" -> IO.println("Color del sol");
            default -> IO.println("Lo siento, ese color es muy aburrido");
        }
    }
}
