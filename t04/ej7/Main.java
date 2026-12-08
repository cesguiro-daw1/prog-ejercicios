import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    static void main() {
        Estudiante marta = new Estudiante("33333333P", "Marta");
        Estudiante ana = new Estudiante("11111111H", "Ana");
        Estudiante luis = new Estudiante("22222222J", "Luis");
        Estudiante anaRepetida = new Estudiante("11111111H", "Ana");

        Set<Estudiante> sinRepetidos = new HashSet<>();
        sinRepetidos.add(ana);
        IO.println("¿Se ha añadido el repetido? " + sinRepetidos.add(anaRepetida));
        IO.println("Estudiantes en el HashSet: " + sinRepetidos.size());

        Set<Estudiante> ordenados = new TreeSet<>();
        ordenados.add(marta);
        ordenados.add(ana);
        ordenados.add(luis);
        IO.println("TreeSet: " + ordenados);
    }
}
