public class InventoryManager extends Product implements Sellable {
    private String supplierName;
    private String storageLocation;

    public InventoryManager() {}

    public InventoryManager(String id, String name, double price, int qty, String category,
                            String supplier, String location) {
        super(id, name, price, qty, category);
        this.supplierName = supplier;
        this.storageLocation = location;
    }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }

    @Override
    public double calculateDiscount() { return getPrice() * 0.1; }

    @Override
    public double applyTax() { return getPrice() * 0.18; }

    @Override
    public boolean checkAvailability() { return getQuantity() > 0; }

    @Override
    public double calculateTotalValue() { return getPrice() * getQuantity(); }

    @Override
    public void updateStock(int qty) { setQuantity(getQuantity() + qty); }

    @Override
    public boolean validateProduct() { return getPrice() > 0 && getQuantity() >= 0; }

    @Override
    public void generateReport() { System.out.println("Report: " + toString()); }

    @Override
    public String getCategoryDescription() { return "General product"; }

    @Override
    public void processSale(int quantity) {
        if (quantity <= getQuantity()) {
            setQuantity(getQuantity() - quantity);
        }
    }

    @Override
    public double calculateFinalPrice(int quantity) {
        return (getPrice() * quantity) - calculateDiscount() + applyTax();
    }

    @Override
    public void printReceipt() {
        System.out.println("Receipt: " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + " Supplier: " + supplierName;
    }
}
