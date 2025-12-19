package models;

import java.time.LocalDateTime;

public class PurchaseOrder {
    private int poId;
    private int supplierId;
    private int warehouseId;
    private String status;
    private LocalDateTime createdAt;

    public PurchaseOrder(int poId, int supplierId, int warehouseId, String status, LocalDateTime createdAt) {
        this.poId = poId;
        this.supplierId = supplierId;
        this.warehouseId = warehouseId;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getPoId() { return poId; }
    public int getSupplierId() { return supplierId; }
    public int getWarehouseId() { return warehouseId; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
