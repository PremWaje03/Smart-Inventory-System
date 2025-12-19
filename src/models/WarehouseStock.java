package models;

public class WarehouseStock {
    private int id;
    private int warehouseId;
    private int itemId;
    private int qtyAvailable;
    private int qtyReserved;

    public WarehouseStock(int id, int warehouseId, int itemId, int qtyAvailable, int qtyReserved) {
        this.id = id;
        this.warehouseId = warehouseId;
        this.itemId = itemId;
        this.qtyAvailable = qtyAvailable;
        this.qtyReserved = qtyReserved;
    }

    public int getId() { return id; }
    public int getWarehouseId() { return warehouseId; }
    public int getItemId() { return itemId; }
    public int getQtyAvailable() { return qtyAvailable; }
    public int getQtyReserved() { return qtyReserved; }

    public void setQtyAvailable(int qtyAvailable) { this.qtyAvailable = qtyAvailable; }
    public void setQtyReserved(int qtyReserved) { this.qtyReserved = qtyReserved; }
}
