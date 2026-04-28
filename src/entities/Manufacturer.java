package entities;

public class Manufacturer extends User {

    private String factoryName;

    public Manufacturer() {
        super();
        this.factoryName = "";
    }

    public Manufacturer(String name, String email, String password, String factoryName) {
        super(name, email, password);
        this.factoryName = factoryName;
    }

    public String getFactoryName() {
        return factoryName;
    }

    public void setFactoryName(String factoryName) {
        this.factoryName = factoryName;
    }

    public void planProductionSchedule(String startDate, int plannedQuantity) {
        System.out.println(startDate + " " + plannedQuantity);
    }
}
