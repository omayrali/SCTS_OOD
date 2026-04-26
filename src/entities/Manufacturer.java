/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author Omayr
 */
public class Manufacturer extends User {

    private String factoryName;

    public Manufacturer(String name, String email, String password, String factoryName) {
        super(name, email, password);
        this.factoryName = factoryName;
    }

    String getFactoryName() {
        return factoryName;
    }

    void setFactoryName(String factoryName) {
        this.factoryName = factoryName;
    }

    void planProductionSchedule(String startDate, int plannedQuantity) {
        // TODO
    }
}
