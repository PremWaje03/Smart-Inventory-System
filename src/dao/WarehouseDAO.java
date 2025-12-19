package dao;

import models.Warehouse;
import java.util.List;

public interface WarehouseDAO {
    void addWarehouse(Warehouse warehouse);
    List<Warehouse> getAllWarehouses();
}
