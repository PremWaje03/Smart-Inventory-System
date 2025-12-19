package dao;

import models.Category;
import java.util.List;

public interface CategoryDAO {
    void addCategory(Category category);
    List<Category> getAllCategories();
}
