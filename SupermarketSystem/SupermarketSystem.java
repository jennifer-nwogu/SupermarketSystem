public class SupermarketSystem {
    public static void main(String[] args) {
        FoodProduct product = new FoodProduct("P1", "Milk", 1000, 10, "SupplierA", "A1", "2026-12-01");
        Customer customer = new Customer("C1", "John", "0780000000");
        Order order = new Order("O1", product, 2);

        product.processSale(2);

        System.out.println(product);
        System.out.println(customer);
        System.out.println(order);
    }
}
