public class Main {

    static void main() {
        Product first = new Product("Teclado", 25.5, 10);
        Product second = new Product("Teclado", 25.5, 10);

        // == compara las referencias: son dos objetos distintos, así que es false.
        IO.println("¿Son el mismo producto? " + (first == second));
    }
}
