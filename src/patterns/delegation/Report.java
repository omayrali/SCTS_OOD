/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.delegation;

/**
 *
 * @author Omayr
 */
public class Report {

    private String content;
    private ReportFormatter formatter;

    public Report(String content, ReportFormatter formatter) {
        this.content = content;
        this.formatter = formatter;
    }

    public void setFormatter(ReportFormatter formatter) {
        this.formatter = formatter;
    }

    public String generateReport() {
        if (formatter == null) {
            throw new IllegalStateException("Formatter is not set.");
        }
        return formatter.format(content);
    }

    public String format(String data) {
        if (formatter == null) {
            throw new IllegalStateException("Formatter is not set.");
        }
        return formatter.format(data);
    }

    public String exportReport() {
        return "Exported Report:\n" + generateReport();
    }

    public void setContent(String content) {
        this.content = content;
    }
}
