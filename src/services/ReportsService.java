package services;

import db.DBConnection;
import java.sql.*;

public class ReportsService {

    // 1. Stock Report
    public void stockReport() {
        System.out.println("\n===== STOCK REPORT =====");

        String sql = "SELECT w.name AS warehouse, i.name AS item, " +
                     "ws.quantity_available, ws.quantity_reserved " +
                     "FROM warehouse_stock ws " +
                     "JOIN warehouses w ON ws.warehouse_id = w.warehouse_id " +
                     "JOIN items i ON ws.item_id = i.item_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getString("warehouse") + " | " +
                                   rs.getString("item") + " | Avail: " +
                                   rs.getInt("quantity_available") + " | Reserved: " +
                                   rs.getInt("quantity_reserved"));
            }

        } catch (Exception e) {
            System.out.println("Error generating stock report: " + e.getMessage());
        }
    }

    // 2. Low Stock Report
    public void lowStockReport() {
        System.out.println("\n===== LOW STOCK REPORT =====");

        String sql = "SELECT i.name, ws.quantity_available, i.reorder_level " +
                     "FROM warehouse_stock ws " +
                     "JOIN items i ON ws.item_id = i.item_id " +
                     "WHERE ws.quantity_available < i.reorder_level";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getString("name") + " | Avail: " +
                                   rs.getInt("quantity_available") +
                                   " | Reorder Level: " + rs.getInt("reorder_level"));
            }

        } catch (Exception e) {
            System.out.println("Error generating low stock report: " + e.getMessage());
        }
    }

    // 3. Movement Report
    public void movementReport() {
        System.out.println("\n===== STOCK MOVEMENT HISTORY =====");

        String sql = "SELECT * FROM stock_movements ORDER BY movement_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getTimestamp("movement_date") +
                                   " | Item: " + rs.getInt("item_id") +
                                   " | Qty: " + rs.getInt("change_qty") +
                                   " | Reason: " + rs.getString("reason"));
            }

        } catch (Exception e) {
            System.out.println("Error generating movement report: " + e.getMessage());
        }
    }
}
