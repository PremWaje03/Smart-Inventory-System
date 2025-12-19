package dao;

import models.PurchaseOrderItem;
import java.util.List;

public interface PurchaseOrderItemDAO {
    void addItem(PurchaseOrderItem item);
    List<PurchaseOrderItem> getByPurchaseOrder(int poId);
}
