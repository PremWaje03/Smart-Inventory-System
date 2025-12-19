package dao.imp1;

import dao.ItemDAO;
import db.DBConnection;
import models.Item;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAOImpl implements ItemDAO {

    @Override
    public void addItem(Item item) {
        String sql = "INSERT INTO items(name, category_id, supplier_id, sku, reorder_level, unit_price) VALUES(?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setInt(2, item.getCategoryId());
            ps.setInt(3, item.getSupplierId());
            ps.setString(4, item.getSku());
            ps.setInt(5, item.getReorderLevel());
            ps.setDouble(6, item.getUnitPrice());

            ps.executeUpdate();

            System.out.println("✅ Item added successfully!");

        } catch (Exception e) {
            System.out.println("Error adding item: " + e.getMessage());
        }
    }

    @Override
    public List<Item> getAllItems() {
        List<Item> list = new ArrayList<>();
        String sql = "SELECT * FROM items";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Item(
                        rs.getInt("item_id"),
                        rs.getString("name"),
                        rs.getInt("category_id"),
                        rs.getInt("supplier_id"),
                        rs.getString("sku"),
                        rs.getInt("reorder_level"),
                        rs.getDouble("unit_price")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error fetching items: " + e.getMessage());
        }
        return list;
    }

    @Override
    public Item getItemById(int id) {
        String sql = "SELECT * FROM items WHERE item_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Item(
                        rs.getInt("item_id"),
                        rs.getString("name"),
                        rs.getInt("category_id"),
                        rs.getInt("supplier_id"),
                        rs.getString("sku"),
                        rs.getInt("reorder_level"),
                        rs.getDouble("unit_price")
                );
            }

        } catch (Exception e) {
            System.out.println("Error fetching item: " + e.getMessage());
        }
        return null;
    }
}
