public class Ordenador {

    private String marca;
    private Procesador cpu;

    public Ordenador(String marca, Procesador cpu) {
        this.marca = marca;
        this.cpu = cpu;
    }

    public void ejecutarTarea() {
        IO.println("El ordenador " + marca + " inicia una tarea");
        cpu.procesarData();
    }
}
