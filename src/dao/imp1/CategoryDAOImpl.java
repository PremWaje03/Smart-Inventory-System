package dao.imp1;

import dao.CategoryDAO;
import db.DBConnection;
import models.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAOImpl implements CategoryDAO {

    @Override
    public void addCategory(Category category) {
        String sql = "INSERT INTO categories(name, description) VALUES(?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, category.getName());
            ps.setString(2, category.getDescription());
            ps.executeUpdate();

            System.out.println("✅ Category added successfully!");

        } catch (Exception e) {
            System.out.println("Error adding category: " + e.getMessage());
        }
    }

    @Override
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM categories";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Category(
                        rs.getInt("category_id"),
                        rs.getString("name"),
                        rs.getString("description")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error fetching categories: " + e.getMessage());
        }
        return list;
    }
}
