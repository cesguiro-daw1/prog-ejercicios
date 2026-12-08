public class Main {

    static void main() {
        Order order = new Order(1, ProductDb.getById(3), 2);

        IO.println("Total: " + order.calculateTotal() + " €");
        IO.println("Estado: " + order.getStatus().getDescription());

        order.setStatus(OrderStatus.PROCESSING);
        IO.println("Estado: " + order.getStatus().getDescription());

        order.setStatus(OrderStatus.SHIPPED);

        switch (order.getStatus()) {
            case PENDING, PROCESSING -> IO.println("El pedido todavía no ha salido");
            case SHIPPED -> IO.println("El pedido está de camino");
            case DELIVERED -> IO.println("El pedido ha llegado");
            case CANCELLED -> IO.println("El pedido se ha cancelado");
        }
    }
}
