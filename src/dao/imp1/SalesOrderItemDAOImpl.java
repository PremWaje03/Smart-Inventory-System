package dao.imp1;

import dao.SalesOrderItemDAO;
import db.DBConnection;
import models.SalesOrderItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalesOrderItemDAOImpl implements SalesOrderItemDAO {

    @Override
    public void addItem(SalesOrderItem item) {
        String sql = "INSERT INTO sales_order_items(so_id, item_id, ordered_qty) VALUES(?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, item.getSoId());
            ps.setInt(2, item.getItemId());
            ps.setInt(3, item.getOrderedQty());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error adding sales item: " + e.getMessage());
        }
    }

    @Override
    public List<SalesOrderItem> getItemsByOrder(int soId) {
        List<SalesOrderItem> list = new ArrayList<>();
        String sql = "SELECT * FROM sales_order_items WHERE so_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, soId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new SalesOrderItem(
                        rs.getInt("id"),
                        soId,
                        rs.getInt("item_id"),
                        rs.getInt("ordered_qty")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error fetching items: " + e.getMessage());
        }
        return list;
    }
}
