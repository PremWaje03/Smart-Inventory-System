package dao.imp1;

import dao.PurchaseOrderItemDAO;
import db.DBConnection;
import models.PurchaseOrderItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PurchaseOrderItemDAOImpl implements PurchaseOrderItemDAO {

    @Override
    public void addItem(PurchaseOrderItem item) {
        String sql = "INSERT INTO purchase_order_items(po_id, item_id, ordered_qty) VALUES(?,?,?)";

        try (var conn = DBConnection.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setInt(1, item.getPoId());
            ps.setInt(2, item.getItemId());
            ps.setInt(3, item.getOrderedQty());
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error adding PO item: " + e.getMessage());
        }
    }

    @Override
    public List<PurchaseOrderItem> getByPurchaseOrder(int poId) {
        List<PurchaseOrderItem> list = new ArrayList<>();
        String sql = "SELECT * FROM purchase_order_items WHERE po_id=?";

        try (var conn = DBConnection.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setInt(1, poId);
            var rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new PurchaseOrderItem(
                        rs.getInt("id"),
                        poId,
                        rs.getInt("item_id"),
                        rs.getInt("ordered_qty"),
                        rs.getInt("received_qty")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error fetching PO items: " + e.getMessage());
        }
        return list;
    }
}
