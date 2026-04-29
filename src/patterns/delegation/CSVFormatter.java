
package patterns.delegation;

public class CSVFormatter implements ReportFormatter {

    @Override
    public String format(String data) {
        if (data == null || data.trim().isEmpty()) {
            return "report_data\nNo data available";
        }

        String[] lines = data.replace("\r\n", "\n").replace('\r', '\n').split("\n");
        if (lines.length == 0) {
            return "report_data\nNo data available";
        }

        StringBuilder csv = new StringBuilder();
        boolean hasTabularRows = lines[0].contains("\t");

        if (!hasTabularRows) {
            csv.append("report_data").append('\n');
            for (String line : lines) {
                csv.append(escapeCsv(line)).append('\n');
            }
            return csv.toString();
        }

        for (String line : lines) {
            String[] cells = line.split("\t", -1);
            for (int i = 0; i < cells.length; i++) {
                csv.append(escapeCsv(cells[i]));
                if (i < cells.length - 1) {
                    csv.append(',');
                }
            }
            csv.append('\n');
        }

        return csv.toString();
    }

    private String escapeCsv(String value) {
        String safe = value == null ? "" : value;
        boolean mustQuote = safe.contains(",") || safe.contains("\"") || safe.contains("\n");
        safe = safe.replace("\"", "\"\"");
        return mustQuote ? "\"" + safe + "\"" : safe;
    }
}
