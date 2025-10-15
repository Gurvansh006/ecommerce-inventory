public class InventoryTracker {

    public int getQuantity(String sku) {
        // stub for now
        return 25;
    }

  
    public String checkStockLevel(String sku) {
        int qty = getQuantity(sku);
        if (qty > 20) return "HIGH";
        if (qty >= 5) return "MEDIUM";
        return "LOW";
    }

    public boolean alertLowStock(String sku) {
        int qty = getQuantity(sku);
        return qty < 5; 
    }
}
