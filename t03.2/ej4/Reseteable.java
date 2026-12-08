public interface Reseteable {

    void resetear();

    default void diagnostico() {
        IO.println("Ejecutando comprobación del sistema...");
    }
}
