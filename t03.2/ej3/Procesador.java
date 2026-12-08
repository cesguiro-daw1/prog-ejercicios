public class Procesador {

    private String modelo;
    private double frecuenciaGhz;

    public Procesador(String modelo, double frecuenciaGhz) {
        this.modelo = modelo;
        this.frecuenciaGhz = frecuenciaGhz;
    }

    public void procesarData() {
        IO.println("Procesando datos con " + modelo + " a " + frecuenciaGhz + " GHz");
    }
}
