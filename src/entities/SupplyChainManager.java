/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import patterns.delegation.Report;

/**
 *
 * @author Omayr
 */
public class SupplyChainManager extends User {

    private String department;
    private String region;
    private Report report;

    SupplyChainManager(String name, String email, String password, String department, String region, Report report) {
        super(name, email, password);
        this.department = department;
        this.region = region;
        this.report = report;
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

    String generateAuditReport(String startDate, String endDate) {
        // TODO
        return "./";
    }

    void exportReportFile() {
        // TODO
    }

    void update() {
        // TODO
    }
}
