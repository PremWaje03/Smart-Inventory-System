package models;

public class SalesOrderItem {
    private int id;
    private int soId;
    private int itemId;
    private int orderedQty;

    public SalesOrderItem(int id, int soId, int itemId, int orderedQty) {
        this.id = id;
        this.soId = soId;
        this.itemId = itemId;
        this.orderedQty = orderedQty;
    }
 public int getId() {
        return id;
    }

    public int getSoId() {
        return soId;
    }
    public int getItemId() { return itemId; }
    public int getOrderedQty() { return orderedQty; }
}
