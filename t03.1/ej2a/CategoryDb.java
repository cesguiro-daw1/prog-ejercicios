public class CategoryDb {

    private static Category[] categories = {
            new Category(1, "Libros", "Libros en papel"),
            new Category(2, "Electrónica", "Dispositivos y accesorios")
    };

    public static Category getById(long id) {
        for (Category category : categories) {
            if (category.getId() == id) {
                return category;
            }
        }
        return null;
    }
}
