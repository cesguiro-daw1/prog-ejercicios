public class FirstMultiple {

    static void main() {
        int number = Integer.parseInt(IO.readln("Número: "));
        int start = Integer.parseInt(IO.readln("Inicio del rango: "));
        int end = Integer.parseInt(IO.readln("Fin del rango: "));

        int current = start;

        while (current <= end) {
            if (current % number == 0 && current != number) {
                break;
            }
            current++;
        }

        if (current <= end) {
            IO.println("Primer múltiplo de " + number + " entre " + start + " y " + end + ": " + current);
        } else {
            IO.println("No hay ningún múltiplo de " + number + " entre " + start + " y " + end);
        }
    }
}
