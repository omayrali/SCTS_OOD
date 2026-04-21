/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import enums.InventoryLevel;
import java.util.ArrayList;
import java.util.List;
import patterns.observer.Observer;

/**
 *
 * @author Omayr
 */
public class Inventory {

    private int inventoryId;
    private ArrayList<InventoryItem> items;
    private Warehouse warehouse;
    private List<Observer> observers;

    public Inventory(int inventoryId, ArrayList<InventoryItem> items, Warehouse warehouse, List<Observer> observers) {
        this.inventoryId = inventoryId;
        this.items = items;
        this.warehouse = warehouse;
        this.observers = observers;
    }

    public int getInventoryId() {
        return inventoryId;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public void addItem(InventoryItem item) {
    }

    public void removeItem(int itemID) {
    }

    public InventoryItem getItemByGoodId(int goodID) {
        return null;
    }

    public InventoryLevel getInventoryLevel() {
        return null;
    }

    public void updateStorage(int goodID, String location, String date) {
    }

    public void registerObserver(Object o) {
    }
}
