public class Order {
    private String orderId;
    private Product product;
    private int quantity;

    public Order(String orderId, Product product, int quantity) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
    }

    public double calculateTotalPrice() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "Order: " + orderId + " Total: " + calculateTotalPrice();
    }
}
