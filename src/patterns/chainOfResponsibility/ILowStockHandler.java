package patterns.chainOfResponsibility;

public interface ILowStockHandler {

    void setSuccessor(ILowStockHandler handler);

    void handleAlert(int goodId, int quantity);
}
