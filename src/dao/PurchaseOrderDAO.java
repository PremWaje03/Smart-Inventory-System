package dao;

import models.PurchaseOrder;

public interface PurchaseOrderDAO {
    int createOrder(int supplierId, int warehouseId);
    void updateStatus(int poId, String status);
    PurchaseOrder getById(int poId);
}
