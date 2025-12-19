package services;

import dao.*;
import dao.imp1.*;
import models.*;
import java.sql.Connection;
import java.sql.PreparedStatement;


public class SalesOrderService {

    private SalesOrderDAO soDAO = new SalesOrderDAOImpl();
    private SalesOrderItemDAO soiDAO = new SalesOrderItemDAOImpl();
    private WarehouseStockDAO stockDAO = new WarehouseStockDAOImpl();

    public void createSalesOrder(int warehouseId, int itemId, int qty) {

        // 1. Check stock availability
        WarehouseStock stock = stockDAO.getStock(warehouseId, itemId);

        if (stock == null) {
            System.out.println("❌ No stock record exists for this warehouse/item!");
            return;
        }

        if (stock.getQtyAvailable() < qty) {
            System.out.println("❌ Not enough stock! Available: " + stock.getQtyAvailable());
            return;
        }

        // 2. Create empty order
        int orderId = soDAO.createOrder(warehouseId);

        // 3. Add item to order
        soiDAO.addItem(new SalesOrderItem(0, orderId, itemId, qty));

        // 4. Reserve stock
        int newAvail = stock.getQtyAvailable() - qty;
        int newRes = stock.getQtyReserved() + qty;

        String sql = "UPDATE warehouse_stock SET quantity_available=?, quantity_reserved=? WHERE warehouse_id=? AND item_id=?";

        try (var conn = db.DBConnection.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newAvail);
            ps.setInt(2, newRes);
            ps.setInt(3, warehouseId);
            ps.setInt(4, itemId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error reserving stock: " + e.getMessage());
        }

        // 5. Confirm order
        soDAO.updateStatus(orderId, "CONFIRMED");

        System.out.println("✅ ORDER CREATED!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Reserved Qty: " + qty);
    }

    public void cancelOrder(int soId) {
    SalesOrder order = soDAO.getOrderById(soId);

    if (order == null) {
        System.out.println("❌ Invalid Order ID");
        return;
    }

    var items = soiDAO.getItemsByOrder(soId);

    for (var i : items) {

        WarehouseStock stock = stockDAO.getStock(order.getWarehouseId(), i.getItemId());

        int newAvail = stock.getQtyAvailable() + i.getOrderedQty();
        int newRes = stock.getQtyReserved() - i.getOrderedQty();

        // Update available quantity
        stockDAO.updateStock(order.getWarehouseId(), i.getItemId(), newAvail);

        // Update reserved quantity
        String sql = "UPDATE warehouse_stock SET quantity_reserved=? WHERE warehouse_id=? AND item_id=?";

        try (Connection conn = db.DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newRes);
            ps.setInt(2, order.getWarehouseId());
            ps.setInt(3, i.getItemId());
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error updating reserved qty: " + e.getMessage());
        }
    }

    // Set final status AFTER ALL ITEMS ARE UPDATED
    soDAO.updateStatus(soId, "CANCELLED");
    System.out.println("⚠ Order Cancelled & Stock Restored!");
}

}
