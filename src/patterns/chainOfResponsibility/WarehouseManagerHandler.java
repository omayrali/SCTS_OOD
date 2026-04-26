/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.chainOfResponsibility;

/**
 *
 * @author omarhashad
 */
public class WarehouseManagerHandler extends LowStockHandler {

    @Override
    public void handleAlert(int goodId, int quantity) {
        // Warehouse manager handles moderate shortages using internal redistribution.
        if (quantity >= 15) {
            System.out.println("WarehouseManager handled low-stock alert for Good ID " + goodId
                    + " with quantity " + quantity + ". Initiating internal stock transfer.");
            return;
        }

        if (getSuccessor() != null) {
            getSuccessor().handleAlert(goodId, quantity);
            return;
        }

        System.out.println("No successor found to handle low-stock alert for Good ID " + goodId + ".");
    }
}
