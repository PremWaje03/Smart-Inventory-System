package services;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class MovementService {

    public static void log(int warehouseId, int itemId, int qty, String reason) {
        String sql = "INSERT INTO stock_movements(warehouse_id, item_id, change_qty, reason) VALUES(?,?,?,?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, warehouseId);
            ps.setInt(2, itemId);
            ps.setInt(3, qty);
            ps.setString(4, reason);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error logging movement: " + e.getMessage());
        }
    }
}
