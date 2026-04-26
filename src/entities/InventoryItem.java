/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import enums.InventoryLevel;

/**
 *
 * @author omarhashad
 */
    public class InventoryItem {

    private int itemId;
    private int quantity;
    private Good good;
    private InventoryLevel inventoryLevel;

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
    }

    public void removeItem(int itemID) {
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
