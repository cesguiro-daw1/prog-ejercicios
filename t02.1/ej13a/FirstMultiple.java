public class FirstMultiple {

    static void main() {
        int number = Integer.parseInt(IO.readln("Número: "));
        int start = Integer.parseInt(IO.readln("Inicio del rango: "));
        int end = Integer.parseInt(IO.readln("Fin del rango: "));

        int current = start;
        boolean found = false;

        while (current <= end && !found) {
            if (current % number == 0 && current != number) {
                found = true;
            } else {
                current++;
            }
        }

        if (found) {
            IO.println("Primer múltiplo de " + number + " entre " + start + " y " + end + ": " + current);
        } else {
            IO.println("No hay ningún múltiplo de " + number + " entre " + start + " y " + end);
        }
    }
}
