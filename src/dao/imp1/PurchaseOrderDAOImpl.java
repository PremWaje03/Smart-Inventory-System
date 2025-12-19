package dao.imp1;

import dao.PurchaseOrderDAO;
import db.DBConnection;
import models.PurchaseOrder;

import java.sql.*;
import java.time.LocalDateTime;

public class PurchaseOrderDAOImpl implements PurchaseOrderDAO {

    @Override
    public int createOrder(int supplierId, int warehouseId) {
        String sql = "INSERT INTO purchase_orders(supplier_id, warehouse_id) VALUES(?,?)";

        try (var conn = DBConnection.getConnection();
             var ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, supplierId);
            ps.setInt(2, warehouseId);
            ps.executeUpdate();

            var rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            System.out.println("Error creating PO: " + e.getMessage());
        }
        return -1;
    }

    @Override
    public void updateStatus(int poId, String status) {
        String sql = "UPDATE purchase_orders SET status=? WHERE po_id=?";

        try (var conn = DBConnection.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, poId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error updating PO: " + e.getMessage());
        }
    }

    @Override
    public PurchaseOrder getById(int poId) {
        String sql = "SELECT * FROM purchase_orders WHERE po_id=?";

        try (var conn = DBConnection.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setInt(1, poId);
            var rs = ps.executeQuery();

            if (rs.next()) {
                return new PurchaseOrder(
                    rs.getInt("po_id"),
                    rs.getInt("supplier_id"),
                    rs.getInt("warehouse_id"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at").toLocalDateTime()
                );
            }

        } catch (Exception e) {
            System.out.println("Error fetching PO: " + e.getMessage());
        }
        return null;
    }
}
