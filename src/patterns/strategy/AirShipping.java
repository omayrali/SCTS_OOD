/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.strategy;

/**
 *
 * @author Omayr
 */
public class AirShipping implements ShippingStrategy {

    @Override
    public void ship() {
        System.out.println("Shipping via Air ");
    }

    @Override
    public float calculateCost() {
        return 500.0f;
    }

    @Override
    public String estimateDeliveryTime() {
        return "2 days";
    }
}
