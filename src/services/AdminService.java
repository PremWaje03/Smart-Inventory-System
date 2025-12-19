package services;

import dao.*;
import dao.imp1.*;
import models.*;

import java.util.List;

public class AdminService {

    private WarehouseDAO warehouseDAO = new WarehouseDAOImpl();
    private CategoryDAO categoryDAO = new CategoryDAOImpl();
    private SupplierDAO supplierDAO = new SupplierDAOImpl();
    private UserDAO userDAO = new UserDAOImpl();

    public void addWarehouse(String name, String location) {
        warehouseDAO.addWarehouse(new Warehouse(0, name, location));
    }

    public void addCategory(String name, String desc) {
        categoryDAO.addCategory(new Category(0, name, desc));
    }

    public void addSupplier(String name, String contact, String email) {
        supplierDAO.addSupplier(new Supplier(0, name, contact, email));
    }

    public void addUser(String username, String password, String role) {
        User u = new User(0, username, password, role);
        userDAO.addUser(u);
    }

    public List<Warehouse> getWarehouses() { return warehouseDAO.getAllWarehouses(); }
    public List<Category> getCategories() { return categoryDAO.getAllCategories(); }
    public List<Supplier> getSuppliers() { return supplierDAO.getAllSuppliers(); }
}
