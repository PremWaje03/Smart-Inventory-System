package dao.imp1;

import dao.WarehouseDAO;
import db.DBConnection;
import models.Warehouse;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WarehouseDAOImpl implements WarehouseDAO {

    @Override
    public void addWarehouse(Warehouse warehouse) {
        String sql = "INSERT INTO warehouses(name, location) VALUES(?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, warehouse.getName());
            ps.setString(2, warehouse.getLocation());
            ps.executeUpdate();

            System.out.println("✅ Warehouse added successfully!");

        } catch (Exception e) {
            System.out.println("Error adding warehouse: " + e.getMessage());
        }
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        List<Warehouse> list = new ArrayList<>();
        String sql = "SELECT * FROM warehouses";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Warehouse w = new Warehouse(
                        rs.getInt("warehouse_id"),
                        rs.getString("name"),
                        rs.getString("location")
                );
                list.add(w);
            }

        } catch (Exception e) {
            System.out.println("Error fetching warehouses: " + e.getMessage());
        }
        return list;
    }
}
