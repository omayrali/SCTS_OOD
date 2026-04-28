package entities;

import enums.InventoryLevel;

public class InventoryItem {

    private int itemId;
    private int quantity;
    private Good good;
    private InventoryLevel inventoryLevel;

    public InventoryItem() {
        this.itemId = 0;
        this.quantity = 0;
        this.good = new Good();
        this.inventoryLevel = InventoryLevel.HIGH;
    }

    public InventoryItem(int itemId, int quantity, Good good, InventoryLevel inventoryLevel) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.good = good;
        this.inventoryLevel = inventoryLevel;
    }

    public int getItemId() {
        return itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Good getGood() {
        return good;
    }

    public void addItem(InventoryItem item) {
        if (item == null) {
            return;
        }

        if (good == null) {
            good = item.getGood();
        }

        quantity += item.getQuantity();
    }

    public void removeItem(int itemID) {
        if (this.itemId == itemID) {
            quantity = 0;
        }
    }

    public void setGood(Good good) {
        this.good = good;
    }

    public InventoryLevel getInventoryLevel() {
        return inventoryLevel;
    }

    public void setInventoryLevel(InventoryLevel inventoryLevel) {
        this.inventoryLevel = inventoryLevel;
    }
}
