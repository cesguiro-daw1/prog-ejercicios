public class Age {

    static void main() {
        int age = Integer.parseInt(IO.readln("Edad: "));

        if (age >= 18) {
            IO.println("Puedes pasar");
        } else {
            IO.println("No puedes pasar");
        }
    }
}
