public class FoodProduct extends InventoryManager {
    private String expiryDate;

    public FoodProduct(String id, String name, double price, int qty, String supplier, String location, String expiryDate) {
        super(id, name, price, qty, "Food", supplier, location);
        this.expiryDate = expiryDate;
    }

    @Override
    public double calculateDiscount() { return getPrice() * 0.15; }

    @Override
    public String getCategoryDescription() { return "Food item"; }

    @Override
    public String toString() {
        return super.toString() + " Expiry: " + expiryDate;
    }
}
