/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author Omayr
 */
public class WarehouseManager extends User {

    private Warehouse warehouse;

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
