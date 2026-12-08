public class Main {

    static void main() {
        Product first = new Product("Teclado", 25.5, 10);
        Product second = new Product("Teclado", 25.5, 10);

        IO.println("Con ==: " + (first == second));
        IO.println("Con isSameProduct: " + first.isSameProduct(second));
    }
}
