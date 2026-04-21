/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.strategy;

/**
 *
 * @author Omayr
 */
public class LandShipping implements ShippingStrategy {

    @Override
    public void ship() {
        System.out.println("Shipping via Land ");
    }

    @Override
    public float calculateCost() {

        return 200.0f;
    }

    @Override
    public String estimateDeliveryTime() {
        return "7 days";
    }
}
