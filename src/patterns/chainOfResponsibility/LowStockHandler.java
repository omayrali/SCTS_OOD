/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.chainOfResponsibility;

/**
 *
 * @author omarhashad
 */
public abstract class LowStockHandler implements ILowStockHandler {

    private ILowStockHandler successor;

    @Override
    public void setSuccessor(ILowStockHandler handler) {
        this.successor = handler;
    }

    protected ILowStockHandler getSuccessor() {
        return successor;
    }

    @Override
    public abstract void handleAlert(int goodId, int quantity);
}
