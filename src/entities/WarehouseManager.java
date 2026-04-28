package entities;

public class WarehouseManager extends User {

    private Warehouse warehouse;

    public WarehouseManager() {
        super();
        this.warehouse = new Warehouse();
    }

    public WarehouseManager(String name, String email, String password, Warehouse warehouse) {
        super(name, email, password);
        this.warehouse = warehouse;
    }

    Warehouse getWarehouse() {
        return warehouse;
    }

    void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }
}
