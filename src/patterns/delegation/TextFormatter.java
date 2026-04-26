/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.delegation;

/**
 *
 * @author Omayr
 */



public class TextFormatter implements ReportFormatter {

    @Override
    public String format(String data) {
        String safe = data == null ? "" : data;
        return "=== Report (Text) ===\n" + safe;
    }
}
