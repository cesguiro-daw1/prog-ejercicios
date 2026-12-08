public class Age {

    static void main() {
        int age = Integer.parseInt(IO.readln("Edad: "));

        IO.println(age >= 18 ? "Puedes pasar" : "No puedes pasar");
    }
}
