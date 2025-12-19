package models;

public class Item {
    private int itemId;
    private String name;
    private int categoryId;
    private int supplierId;
    private String sku;
    private int reorderLevel;
    private double unitPrice;

    public Item() {}

    public Item(int itemId, String name, int categoryId, int supplierId,
                String sku, int reorderLevel, double unitPrice) {
        this.itemId = itemId;
        this.name = name;
        this.categoryId = categoryId;
        this.supplierId = supplierId;
        this.sku = sku;
        this.reorderLevel = reorderLevel;
        this.unitPrice = unitPrice;
    }

    public int getItemId() { return itemId; }
    public String getName() { return name; }
    public int getCategoryId() { return categoryId; }
    public int getSupplierId() { return supplierId; }
    public String getSku() { return sku; }
    public int getReorderLevel() { return reorderLevel; }
    public double getUnitPrice() { return unitPrice; }

    public void setItemId(int itemId) { this.itemId = itemId; }
    public void setName(String name) { this.name = name; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }
    public void setSku(String sku) { this.sku = sku; }
    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
}
