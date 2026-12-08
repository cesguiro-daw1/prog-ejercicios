public class Main {

    static int withdraw(int saldo, int cantidad) throws SaldoInsuficienteException {
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente: hay " + saldo + " y se han pedido " + cantidad);
        }
        return saldo - cantidad;
    }

    static void probar(int saldo, int cantidad) {
        try {
            IO.println("Saldo restante: " + withdraw(saldo, cantidad));
        } catch (SaldoInsuficienteException e) {
            IO.println(e.getMessage());
        }
    }

    static void main() {
        probar(100, 40);
        probar(100, 100);
        probar(100, 120);
    }
}
