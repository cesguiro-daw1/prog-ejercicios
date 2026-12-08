public class Age {

    static void main() {
        int age = Integer.parseInt(IO.readln("Edad: "));
        String message = "No puedes pasar";

        if (age >= 18) {
            message = "Puedes pasar";
        }

        IO.println(message);
    }
}
