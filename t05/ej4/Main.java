public class Main {

    static int obtenerElemento(int[] numeros, int indice) {
        if (numeros == null) {
            throw new IllegalArgumentException("El array no está disponible");
        }
        if (indice < 0 || indice >= numeros.length) {
            throw new IndexOutOfBoundsException("Índice no válido: " + indice);
        }
        return numeros[indice];
    }

    static void mostrarElemento(int[] numeros, int indice) {
        try {
            IO.println(obtenerElemento(numeros, indice));
        } catch (RuntimeException e) {
            IO.println(e.getMessage());
        }
    }

    static void main() {
        int[] numeros = {10, 20, 30};

        mostrarElemento(numeros, 1);
        mostrarElemento(numeros, -1);
        mostrarElemento(numeros, 3);
        mostrarElemento(null, 0);
    }
}
