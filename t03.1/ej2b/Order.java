public class Order {

    private long id;
    private Product product;
    private int quantity;
    private OrderStatus status;

    public Order(long id, Product product, int quantity) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.status = OrderStatus.PENDING;
    }

    public long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double calculateTotal() {
        return product.getPrice() * quantity;
    }
}
