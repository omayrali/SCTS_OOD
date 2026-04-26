
package patterns.delegation;


public class CSVFormatter implements ReportFormatter {

    @Override
    public String format(String data) {
        String safe = data == null ? "" : data;

        // Keep single-class CSV behavior simple but safer:
        // normalize line endings, then convert lines to comma-separated values
        safe = safe.replace("\r\n", "\n").replace("\r", "\n");

        // Escape quotes first
        safe = safe.replace("\"", "\"\"");

        // If original text has commas/newlines/quotes, wrap in quotes
        boolean needsQuotes = safe.contains(",") || safe.contains("\n") || safe.contains("\"");
        String csvValue = needsQuotes ? "\"" + safe.replace("\n", "\",\"") + "\"" : safe.replace("\n", ",");

        return "report_data\n" + csvValue;
    }
}