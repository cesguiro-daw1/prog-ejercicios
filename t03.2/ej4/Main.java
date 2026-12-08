public class Main {

    static void main() {
        DispositivoIot dispositivo = new DispositivoIot("sensor-01");

        dispositivo.enviar("servidor central");
        dispositivo.resetear();
        dispositivo.diagnostico();
    }
}
