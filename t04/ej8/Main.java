import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    static void matricularAlumno(Map<String, List<String>> mapa, String asignatura, String alumno) {
        if (!mapa.containsKey(asignatura)) {
            mapa.put(asignatura, new ArrayList<>());
        }
        mapa.get(asignatura).add(alumno);
    }

    static void main() {
        Map<String, List<String>> matriculas = new HashMap<>();
        matricularAlumno(matriculas, "Programación", "Ana");
        matricularAlumno(matriculas, "Programación", "Luis");
        matricularAlumno(matriculas, "Bases de Datos", "Marta");
        matricularAlumno(matriculas, "Bases de Datos", "Ana");

        for (Map.Entry<String, List<String>> asignatura : matriculas.entrySet()) {
            IO.println(asignatura.getKey() + ": " + asignatura.getValue());
        }
    }
}
