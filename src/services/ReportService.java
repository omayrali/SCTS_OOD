/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import patterns.delegation.Report;
import patterns.delegation.ReportFormatter;
import patterns.delegation.TextFormatter;
import patterns.delegation.CSVFormatter;

/**
 *
 * @author Omayr
 */
public class ReportService {

    private ReportFormatter formatter;

    public ReportService() {
        this.formatter = new TextFormatter(); // default
    }

    public ReportService(ReportFormatter formatter) {
        this.formatter = formatter;
    }

    public void setFormatter(ReportFormatter formatter) {
        this.formatter = formatter;
    }

    public String generateReport(String data) {
        Report report = new Report(data, formatter);
        return report.generateReport();
    }

    public String exportReport(String data) {
        Report report = new Report(data, formatter);
        return report.exportReport();
    }

    public String generateTextReport(String data) {
        Report report = new Report(data, new TextFormatter());
        return report.generateReport();
    }

    public String generateCsvReport(String data) {
        Report report = new Report(data, new CSVFormatter());
        return report.generateReport();
    }
}
