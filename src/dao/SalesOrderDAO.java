package dao;

import models.SalesOrder;

public interface SalesOrderDAO {
    int createOrder(int warehouseId);
    void updateStatus(int soId, String status);
    SalesOrder getOrderById(int soId);
}
