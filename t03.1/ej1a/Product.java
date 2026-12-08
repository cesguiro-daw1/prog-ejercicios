public class Product {

    public String name;
    public double price;
    public int stockQuantity;

    public void restock(int quantity) {
        stockQuantity += quantity;
    }

    public void sell(int quantity) {
        stockQuantity -= quantity;
    }
}
