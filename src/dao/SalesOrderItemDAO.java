package dao;

import models.SalesOrderItem;
import java.util.List;

public interface SalesOrderItemDAO {
    void addItem(SalesOrderItem item);
    List<SalesOrderItem> getItemsByOrder(int soId);
}
