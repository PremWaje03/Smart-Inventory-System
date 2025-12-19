package services;

import dao.*;
import dao.imp1.*;
import models.PurchaseOrderItem;
import models.WarehouseStock;

public class PurchaseOrderService {

    private PurchaseOrderDAO poDAO = new PurchaseOrderDAOImpl();
    private PurchaseOrderItemDAO poiDAO = new PurchaseOrderItemDAOImpl();
    private WarehouseStockDAO stockDAO = new WarehouseStockDAOImpl();
    private ItemDAO itemDAO = new ItemDAOImpl();

    public void createPurchaseOrder(int supplierId, int warehouseId, int itemId, int qty) {

        int poId = poDAO.createOrder(supplierId, warehouseId);

        poiDAO.addItem(new PurchaseOrderItem(0, poId, itemId, qty, 0));

        System.out.println("✅ Purchase Order Created! PO ID = " + poId);
    }

    public void receivePurchaseOrder(int poId) {

        var po = poDAO.getById(poId);
        var items = poiDAO.getByPurchaseOrder(poId);

        for (var it : items) {

            WarehouseStock st = stockDAO.getStock(po.getWarehouseId(), it.getItemId());

            int newAvail = st.getQtyAvailable() + it.getOrderedQty();

            stockDAO.updateStock(po.getWarehouseId(), it.getItemId(), newAvail);

            System.out.println("📦 Received " + it.getOrderedQty() + " units of item: " + it.getItemId());
        }

        poDAO.updateStatus(poId, "RECEIVED");
        System.out.println("✅ Purchase Order Received & Stock Updated!");
    }
}
