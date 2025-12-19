package models;

public class PurchaseOrderItem {
    private int id;
    private int poId;
    private int itemId;
    private int orderedQty;
    private int receivedQty;

    public PurchaseOrderItem(int id, int poId, int itemId, int orderedQty, int receivedQty) {
        this.id = id;
        this.poId = poId;
        this.itemId = itemId;
        this.orderedQty = orderedQty;
        this.receivedQty = receivedQty;
    }

    public int getPoId() { return poId; }
    public int getItemId() { return itemId; }
    public int getOrderedQty() { return orderedQty; }
    public int getReceivedQty() { return receivedQty; }
}
