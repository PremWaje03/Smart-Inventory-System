package dao;

import models.WarehouseStock;

public interface WarehouseStockDAO {
    WarehouseStock getStock(int warehouseId, int itemId);
    void updateStock(int warehouseId, int itemId, int newQty);
}
