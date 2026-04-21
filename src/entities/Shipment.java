/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import enums.ShipmentState;
import patterns.strategy.ShippingStrategy;

/**
 *
 * @author Omayr
 */
public class Shipment {

    private int shipmentId;
    private String shipmentDate;
    private String deliveryDate;
    private ShipmentState shipmentState;
    //private Shipper shipper;
    //private ArrayList<Event> events;
    private ShippingStrategy shippingStrategy;

    public Shipment(String shipmentDate, String deliveryDate, ShipmentState shipmentState, ShippingStrategy shippingStrategy) {
        this.shipmentDate = shipmentDate;
        this.deliveryDate = deliveryDate;
        this.shipmentState = shipmentState;
        this.shippingStrategy = shippingStrategy;
    }

    public Shipment(int shipmentId) {
        this.shipmentId = shipmentId;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public String getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(String shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public ShipmentState getShipmentState() {
        return shipmentState;
    }

    public void setShipmentState(ShipmentState shipmentState) {
        this.shipmentState = shipmentState;

    }

    public ShippingStrategy getShippingStrategy() {
        return shippingStrategy;
    }

    public void setShippingStrategy(ShippingStrategy shippingStrategy) {
        this.shippingStrategy = shippingStrategy;
    }

    public void ship() {
        if (shippingStrategy != null) {
            shippingStrategy.ship();
        }
    }

    public float calculateCost() {
        if (shippingStrategy != null) {
            return shippingStrategy.calculateCost();
        }
        return 0.0f;
    }

    public String estimateDeliveryTime() {
        if (shippingStrategy != null) {
            return shippingStrategy.estimateDeliveryTime();
        }
        return "0";
    }
}
