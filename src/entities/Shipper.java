package entities;

import java.util.ArrayList;

public class Shipper extends User {

    private String companyName;
    private ArrayList<Shipment> assignedShipments;

    public Shipper(String name, String email, String password, String companyName, ArrayList<Shipment> assignedShipments) {
        super(name, email, password);
        this.companyName = companyName;
        this.assignedShipments = assignedShipments;
    }

    String getCompanyName() {
        return companyName;
    }

    void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    ArrayList<Shipment> viewAssignedShipments() {
        return assignedShipments;
    }

    void reportIssue(int shipmentId, String issue) {
        // TODO
    }
}
