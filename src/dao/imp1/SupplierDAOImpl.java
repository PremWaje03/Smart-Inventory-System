package dao.imp1;

import dao.SupplierDAO;
import db.DBConnection;
import models.Supplier;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAOImpl implements SupplierDAO {

    @Override
    public void addSupplier(Supplier supplier) {
        String sql = "INSERT INTO suppliers(name, contact_no, email) VALUES(?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, supplier.getName());
            ps.setString(2, supplier.getContactNo());
            ps.setString(3, supplier.getEmail());
            ps.executeUpdate();

            System.out.println("✅ Supplier added successfully!");

        } catch (Exception e) {
            System.out.println("Error adding supplier: " + e.getMessage());
        }
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        List<Supplier> list = new ArrayList<>();
        String sql = "SELECT * FROM suppliers";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Supplier(
                        rs.getInt("supplier_id"),
                        rs.getString("name"),
                        rs.getString("contact_no"),
                        rs.getString("email")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error fetching suppliers: " + e.getMessage());
        }
        return list;
    }
}
