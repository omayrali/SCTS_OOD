/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.delegation;

/**
 *
 * @author Omayr
 */
import java.util.Objects;

public class Report {

    private String content;
    private ReportFormatter formatter;

    public Report() {
        this.content = "";
        this.formatter = new TextFormatter();
    }

    public Report(String content, ReportFormatter formatter) {
        this.content = content;
        this.formatter = Objects.requireNonNull(formatter, "Formatter is required.");
    }

    public void setFormatter(ReportFormatter formatter) {
        this.formatter = Objects.requireNonNull(formatter, "Formatter is required.");
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public ReportFormatter getFormatter() {
        return formatter;
    }

    public String generateReport() {
        return formatter.format(content);
    }

    public String exportReport() {
        return "Exported Report:\n" + generateReport();
    }
}