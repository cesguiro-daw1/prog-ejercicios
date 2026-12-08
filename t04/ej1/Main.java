import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    static void main() {
        List<Integer> notas = new ArrayList<>();
        notas.add(7);
        notas.add(4);
        notas.add(9);
        notas.add(6);
        notas.add(9);
        notas.add(5);

        int maxima = Collections.max(notas);
        int minima = Collections.min(notas);
        IO.println("Nota máxima: " + maxima);
        IO.println("Nota mínima: " + minima);

        Collections.sort(notas);
        Collections.reverse(notas);
        IO.println("De mayor a menor: " + notas);

        IO.println("Veces que aparece la máxima: " + Collections.frequency(notas, maxima));

        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        IO.println("Media: " + (double) suma / notas.size());
    }
}
