package models;

import java.time.LocalDateTime;
import java.util.List;

public class SalesOrder {
    private int soId;
    private int warehouseId;
    private String status;
    private LocalDateTime createdAt;
    private List<SalesOrderItem> items;

    public SalesOrder(int soId, int warehouseId, String status, LocalDateTime createdAt) {
        this.soId = soId;
        this.warehouseId = warehouseId;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getSoId() { return soId; }
    public int getWarehouseId() { return warehouseId; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<SalesOrderItem> getItems() { return items; }

    public void setItems(List<SalesOrderItem> items) { this.items = items; }
}
