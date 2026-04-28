package entities;

import java.util.ArrayList;

public class Shipper extends User {

    private String companyName;
    private ArrayList<Shipment> assignedShipments;

    public Shipper() {
        super();
        this.companyName = "";
        this.assignedShipments = new ArrayList<>();
    }

    public Shipper(String name, String email, String password, String companyName, ArrayList<Shipment> assignedShipments) {
        super(name, email, password);
        this.companyName = companyName;
        this.assignedShipments = assignedShipments;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public ArrayList<Shipment> viewAssignedShipments() {
        return assignedShipments;
    }

    public void reportIssue(int shipmentId, String issue) {
        System.out.println(shipmentId + " " + issue);
    }
}
