/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.observer;

/**
 *
 * @author omarhashad
 */
public class InventoryAuditObserver implements Observer {

    private final String observerName;

    public InventoryAuditObserver(String observerName) {
        this.observerName = observerName;
    }

    @Override
    public void update(String eventMessage) {
        System.out.println("[" + observerName + "] Inventory Notification: " + eventMessage);
    }
}
