package dao.imp1;

import dao.SalesOrderDAO;
import db.DBConnection;
import models.SalesOrder;

import java.sql.*;
import java.time.LocalDateTime;

public class SalesOrderDAOImpl implements SalesOrderDAO {

    @Override
    public int createOrder(int warehouseId) {
        String sql = "INSERT INTO sales_orders(warehouse_id) VALUES(?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, warehouseId);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            System.out.println("Error creating order: " + e.getMessage());
        }
        return -1;
    }

    @Override
    public void updateStatus(int soId, String status) {
        String sql = "UPDATE sales_orders SET status=? WHERE so_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, soId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error updating order status: " + e.getMessage());
        }
    }

    @Override
    public SalesOrder getOrderById(int soId) {
        String sql = "SELECT * FROM sales_orders WHERE so_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, soId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new SalesOrder(
                        rs.getInt("so_id"),
                        rs.getInt("warehouse_id"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );
            }

        } catch (Exception e) {
            System.out.println("Error fetching order: " + e.getMessage());
        }
        return null;
    }
}
