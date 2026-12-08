public class Product {

    public String name;
    public double price;
    public int stockQuantity;

    public int restock(int quantity) {
        if (quantity < 0) {
            return -1;
        }
        stockQuantity += quantity;
        return stockQuantity;
    }

    public int sell(int quantity) {
        if (quantity < 0 || quantity > stockQuantity) {
            return -1;
        }
        stockQuantity -= quantity;
        return quantity;
    }
}
