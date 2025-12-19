package services;

import dao.*;
import dao.imp1.*;
import models.*;

import java.util.List;

public class OperatorService {

    private ItemDAO itemDAO = new ItemDAOImpl();
    private WarehouseStockDAO stockDAO = new WarehouseStockDAOImpl();

    public void addItem(Item item) {
        itemDAO.addItem(item);
    }

    public List<Item> getItems() {
        return itemDAO.getAllItems();
    }

    public void updateStock(int warehouseId, int itemId, int newQty) {
        WarehouseStock s = stockDAO.getStock(warehouseId, itemId);

        if (s == null) {
            System.out.println("❌ Stock record does not exist!");
            return;
        }

        int oldQty = s.getQtyAvailable();           // STEP 1 → Get old quantity
        int changeQty = newQty - oldQty;            // STEP 2 → Calculate difference

        // Update stock
        stockDAO.updateStock(warehouseId, itemId, newQty);

        // STEP 3 → Log the stock movement
        MovementService.log(warehouseId, itemId, changeQty, "MANUAL_STOCK_UPDATE");

        // Auto restock logic
        Item item = itemDAO.getItemById(itemId);
        if (newQty < item.getReorderLevel()) {
            System.out.println("⚠ WARNING: Stock below reorder level! Auto Restock Suggested.");
        }
    }
}
