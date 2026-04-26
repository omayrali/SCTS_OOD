/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package patterns.chainOfResponsibility;

/**
 *
 * @author omarhashad
 */
public interface ILowStockHandler {

    void setSuccessor(ILowStockHandler handler);

    void handleAlert(int goodId, int quantity);
}
