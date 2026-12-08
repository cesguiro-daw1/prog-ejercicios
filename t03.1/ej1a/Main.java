public class Main {

    static void main() {
        Product product = new Product();
        product.name = "Teclado";
        product.price = 25.5;
        product.stockQuantity = 10;

        IO.println(product.name + " - " + product.price + " € - " + product.stockQuantity + " unidades");

        product.restock(5);
        IO.println("Stock tras reponer: " + product.stockQuantity);

        product.sell(3);
        IO.println("Stock tras vender: " + product.stockQuantity);

        // Sin validación, el stock queda en negativo.
        product.sell(100);
        IO.println("Stock tras vender de más: " + product.stockQuantity);
    }
}
