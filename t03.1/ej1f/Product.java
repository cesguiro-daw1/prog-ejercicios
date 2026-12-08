public class Product {

    private String name;
    private double price;
    private int stockQuantity;

    public Product(String name, double price, int stockQuantity) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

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

    public boolean isSameProduct(Product other) {
        return other != null
                && name.equals(other.name)
                && price == other.price
                && stockQuantity == other.stockQuantity;
    }
}
