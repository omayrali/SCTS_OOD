/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import enums.InventoryLevel;

/**
 *
 * @author Omayr
 */
public class InventoryItem {

    private int itemId;
    private int quantity;
    private String good; // Good
    private InventoryLevel inventoryLevel;

    public InventoryItem(int itemId, int quantity, String good, InventoryLevel inventoryLevel) {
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

    public String getGood() { // Good
        return good;
    }

    public void setGood(String good) { // Good
        this.good = good;
    }

    public InventoryLevel getInventoryLevel() {
        return inventoryLevel;
    }
}
