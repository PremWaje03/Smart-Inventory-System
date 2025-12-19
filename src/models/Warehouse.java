package models;

public class Warehouse {
    private int warehouseId;
    private String name;
    private String location;

    public Warehouse() {}

    public Warehouse(int warehouseId, String name, String location) {
        this.warehouseId = warehouseId;
        this.name = name;
        this.location = location;
    }

    public int getWarehouseId() { return warehouseId; }
    public String getName() { return name; }
    public String getLocation() { return location; }

    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }
    public void setName(String name) { this.name = name; }
    public void setLocation(String location) { this.location = location; }
}
