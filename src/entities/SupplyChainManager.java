/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.Objects;
import patterns.delegation.Report;
import patterns.delegation.TextFormatter;

/**
 *
 * @author Omayr
 */
public class SupplyChainManager extends User {

    private String department;
    private String region;
    private Report report;

    public SupplyChainManager() {
        super("", "", "");
        this.department = "";
        this.region = "";
        this.report = new Report("", new TextFormatter());
    }

    public SupplyChainManager(String name, String email, String password, String department, String region, Report report) {
        super(name, email, password);
        this.department = department;
        this.region = region;
        this.report = Objects.requireNonNull(report, "Report is required.");
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Report getReport() {
        return report;
    }

    public void setReport(Report report) {
        this.report = Objects.requireNonNull(report, "Report is required.");
    }

    public void generateAuditReport(String startDate, String endDate) {
        StringBuilder builder = new StringBuilder();
        builder.append("Supply Chain Audit\n")
                .append("Manager: ").append(getName()).append("\n")
                .append("Department: ").append(department).append("\n")
                .append("Region: ").append(region).append("\n")
                .append("Start Date: ").append(startDate).append("\n")
                .append("End Date: ").append(endDate).append("\n");

        report.setContent(builder.toString());
    }

    public void exportReportFile() {
        System.out.println(report.exportReport());
    }

    public void update(int inventoryId, int goodId, int quantity) {
        String updateMessage = "Inventory Update\n"
                + "Inventory ID: " + inventoryId + "\n"
                + "Good ID: " + goodId + "\n"
                + "Quantity: " + quantity;
        report.setContent(updateMessage);
    }
}
