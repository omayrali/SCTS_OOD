/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.strategy;

/**
 *
 * @author Omayr
 */
public class SeaShipping implements ShippingStrategy {

    @Override
    public void ship() {
        System.out.println("Shipping via Sea ");
    }

    @Override
    public float calculateCost() {
        return 100.0f;
    }

    @Override
    public String estimateDeliveryTime() {
        return "21 days";
    }
}
