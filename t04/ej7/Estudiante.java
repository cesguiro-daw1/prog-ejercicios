import java.util.Objects;

public class Estudiante implements Comparable<Estudiante> {

    private final String dni;
    private final String nombre;

    public Estudiante(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Estudiante otro = (Estudiante) obj;
        return Objects.equals(dni, otro.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }

    @Override
    public int compareTo(Estudiante otro) {
        int porNombre = nombre.compareTo(otro.nombre);
        if (porNombre != 0) {
            return porNombre;
        }
        return dni.compareTo(otro.dni);
    }

    @Override
    public String toString() {
        return nombre + " (" + dni + ")";
    }
}
