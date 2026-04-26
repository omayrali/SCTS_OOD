/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import enums.InventoryLevel;
import java.util.ArrayList;
import java.util.List;
import patterns.observer.Observer;
import patterns.observer.Subject;

/**
 *
 * @author omarhashad
 */
public class Inventory implements Subject {

    private int inventoryId;
    private ArrayList<InventoryItem> items;
    private Warehouse warehouse;
    private List<Observer> observers;

    public Inventory(int inventoryId, ArrayList<InventoryItem> items, Warehouse warehouse, List<Observer> observers) {
        this.inventoryId = inventoryId;
        this.items = items;
        this.warehouse = warehouse;
        this.observers = (observers != null) ? observers : new ArrayList<>();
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

    public InventoryItem getItemByGoodId(int goodID) {
        for (InventoryItem item : items) {
            if (item.getGood() != null && item.getGood().getGoodId() == goodID) {
                return item;
            }
        }
        return null;
    }

    public InventoryLevel getInventoryLevel() {
        if (items.isEmpty()) {
            return InventoryLevel.LOW;
        }

        int totalQuantity = 0;
        for (InventoryItem item : items) {
            totalQuantity += item.getQuantity();
        }

        double average = (double) totalQuantity / items.size();
        if (average >= 100) {
            return InventoryLevel.HIGH;
        }
        if (average >= 30) {
            return InventoryLevel.INTERMEDIATE;
        }
        return InventoryLevel.LOW;
    }

    public void updateStorage(int goodID, String location) {
        String message = "Storage updated for Good ID " + goodID
                + " at location " + location
                + ". Current inventory level: " + getInventoryLevel();
        notifyObservers(message);
    }

    @Override
    public void registerObserver(Observer observer) {
        if (observer == null) {
            return;
        }

        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String eventMessage) {
        for (Observer observer : observers) {
            observer.update(eventMessage);
        }
    }


}
