/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.delegation;

/**
 *
 * @author Omayr
 */
public class CSVFormatter implements ReportFormatter {

    @Override
    public String format(String data) {
        // Simple CSV style: replace line breaks with commas
        String csv = data.replace("\n", ",");
        return "report_data\n" + csv;
    }
}
