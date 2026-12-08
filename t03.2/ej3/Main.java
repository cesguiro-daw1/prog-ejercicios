public class Main {

    static void main() {
        Procesador procesador = new Procesador("Ryzen 5", 3.7);
        Ordenador ordenador = new Ordenador("Lenovo", procesador);

        ordenador.ejecutarTarea();
    }
}
