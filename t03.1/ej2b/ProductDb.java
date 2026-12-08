public class ProductDb {

    private static Product[] products = {
            new Product(1, "El Quijote", 15.9, 8, CategoryDb.getById(1)),
            new Product(2, "La Celestina", 9.5, 4, CategoryDb.getById(1)),
            new Product(3, "Teclado", 25.5, 10, CategoryDb.getById(2)),
            new Product(4, "Ratón", 12.0, 20, CategoryDb.getById(2))
    };

    public static Product getById(long id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public static Product[] getByCategoryId(long categoryId) {
        // Un array no puede crecer: primero se cuentan los productos y después se copian.
        int count = 0;
        for (Product product : products) {
            if (product.getCategory().getId() == categoryId) {
                count++;
            }
        }

        Product[] result = new Product[count];
        int position = 0;
        for (Product product : products) {
            if (product.getCategory().getId() == categoryId) {
                result[position] = product;
                position++;
            }
        }
        return result;
    }
}
