package entities;

import patterns.observer.Observer;

public class WarehouseManager extends User implements Observer {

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

    @Override
    public void update(String eventMessage) {
        System.out.println(eventMessage);
    }
}
