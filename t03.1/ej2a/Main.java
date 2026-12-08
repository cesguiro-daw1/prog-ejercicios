public class Main {

    static void main() {
        Product product = ProductDb.getById(1);
        if (product != null) {
            IO.println("Producto 1: " + product.getName());
        }

        Category category = CategoryDb.getById(2);
        if (category != null) {
            IO.println("Categoría 2: " + category.getName());
        }

        IO.println("Productos de Electrónica:");
        for (Product item : ProductDb.getByCategoryId(2)) {
            IO.println("- " + item.getName() + " (" + item.getPrice() + " €)");
        }
    }
}
