package patterns.chainOfResponsibility;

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
