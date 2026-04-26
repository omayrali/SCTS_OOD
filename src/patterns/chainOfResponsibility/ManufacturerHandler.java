/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.chainOfResponsibility;

/**
 *
 * @author omarhashad
 */
public class ManufacturerHandler extends LowStockHandler {

    @Override
    public void handleAlert(int goodId, int quantity) {
        System.out.println("Manufacturer handled low-stock alert for Good ID " + goodId
                + " with quantity " + quantity + ". Creating replenishment order.");
    }
}
