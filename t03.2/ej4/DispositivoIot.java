public class DispositivoIot implements Enviable, Reseteable {

    private String idDispositivo;

    public DispositivoIot(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    @Override
    public void enviar(String destino) {
        IO.println("El dispositivo " + idDispositivo + " envía sus datos a " + destino);
    }

    @Override
    public void resetear() {
        IO.println("Reiniciando el dispositivo " + idDispositivo);
    }
}
