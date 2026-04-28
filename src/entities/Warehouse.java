package entities;

import java.util.ArrayList;

public class Warehouse {

    private int warehouseId;
    private String location;
    private ArrayList<Inventory> inventories;

    public Warehouse() {
        this.warehouseId = 0;
        this.location = "";
        this.inventories = new ArrayList<>();
    }

    public Warehouse(int warehouseId, String location) {
        this.inventories = new ArrayList<>();
        this.warehouseId = warehouseId;
        this.location = location;
    }

    public int getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public ArrayList<Inventory> getInventories() {
        return inventories;
    }

    public void addInventory(Inventory inventory) {
        this.inventories.add(inventory);
    }

    public void removeInventory(Inventory inventory) {
        this.inventories.remove(inventory);
    }
}
