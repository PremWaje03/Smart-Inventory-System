package dao.imp1;

import dao.WarehouseStockDAO;
import db.DBConnection;
import models.WarehouseStock;
import java.sql.*;

public class WarehouseStockDAOImpl implements WarehouseStockDAO {

    @Override
    public WarehouseStock getStock(int warehouseId, int itemId) {
        String sql = "SELECT * FROM warehouse_stock WHERE warehouse_id=? AND item_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, warehouseId);
            ps.setInt(2, itemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new WarehouseStock(
                        rs.getInt("id"),
                        warehouseId,
                        itemId,
                        rs.getInt("quantity_available"),
                        rs.getInt("quantity_reserved")
                );
            }

        } catch (Exception e) {
            System.out.println("Error fetching stock: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void updateStock(int warehouseId, int itemId, int newQty) {
        String sql = "UPDATE warehouse_stock SET quantity_available=? WHERE warehouse_id=? AND item_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newQty);
            ps.setInt(2, warehouseId);
            ps.setInt(3, itemId);

            ps.executeUpdate();

            System.out.println("✅ Stock updated successfully!");

        } catch (Exception e) {
            System.out.println("Error updating stock: " + e.getMessage());
        }
    }
}
