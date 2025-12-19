package dao;

import models.Supplier;
import java.util.List;

public interface SupplierDAO {
    void addSupplier(Supplier supplier);
    List<Supplier> getAllSuppliers();
}
