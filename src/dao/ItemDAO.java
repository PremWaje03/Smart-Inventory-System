package dao;

import models.Item;
import java.util.List;

public interface ItemDAO {
    void addItem(Item item);
    List<Item> getAllItems();
    Item getItemById(int id);
}
