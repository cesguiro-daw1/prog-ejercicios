public class Main {

    static void main() {
        Product product = new Product();
        product.name = "Teclado";
        product.price = 25.5;
        product.stockQuantity = 10;

        int stock = product.restock(5);
        if (stock == -1) {
            IO.println("No se ha podido reponer");
        } else {
            IO.println("Stock tras reponer: " + stock);
        }

        if (product.restock(-2) == -1) {
            IO.println("No se puede reponer una cantidad negativa");
        }

        int sold = product.sell(3);
        if (sold == -1) {
            IO.println("No se ha podido vender");
        } else {
            IO.println("Unidades vendidas: " + sold);
        }

        if (product.sell(100) == -1) {
            IO.println("No hay stock suficiente");
        }

        if (product.sell(-1) == -1) {
            IO.println("No se puede vender una cantidad negativa");
        }
    }
}
