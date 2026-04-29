package entities;

import database.NotificationDB;
import enums.InventoryLevel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import main.Session;
import patterns.observer.Observer;
import patterns.observer.Subject;

public class Inventory implements Subject {

    private int inventoryId;
    private ArrayList<InventoryItem> items;
    private Warehouse warehouse;
    private Map<Observer, Integer> observers;

    public Inventory() {
        this.inventoryId = 0;
        this.items = new ArrayList<>();
        this.warehouse = new Warehouse();
        this.observers = new LinkedHashMap<>();
    }

    public Inventory(int inventoryId, ArrayList<InventoryItem> items, Warehouse warehouse, Map<Observer, Integer> observers) {
        this.inventoryId = inventoryId;
        this.items = items;
        this.warehouse = warehouse;
        this.observers = (observers != null) ? observers : new LinkedHashMap<Observer, Integer>();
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
    public void registerObserver(Observer observer, int userId) {
        if (observer == null) {
            return;
        }
        if (!observers.containsKey(observer)) {
            observers.put(observer, userId);
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String eventMessage) {
        NotificationDB ndb = new NotificationDB(Session.db);
        for (Map.Entry<Observer, Integer> entry : observers.entrySet()) {
            Observer observer = entry.getKey();
            int userId = entry.getValue();
            observer.update(eventMessage);
            if (observer instanceof Retailer || observer instanceof SupplyChainManager || observer instanceof WarehouseManager) {
                ndb.addNotification(userId, eventMessage);
            }
        }
    }

}
