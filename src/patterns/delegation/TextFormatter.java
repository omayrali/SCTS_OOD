package patterns.delegation;

public class TextFormatter implements ReportFormatter {

    @Override
    public String format(String data) {
        if (data == null || data.trim().isEmpty()) {
            return "=== Report (Text) ===\nNo data available.";
        }

        String[] lines = data.replace("\r\n", "\n").replace('\r', '\n').split("\n");
        if (lines.length == 0) {
            return "=== Report (Text) ===\nNo data available.";
        }

        String[][] rows = new String[lines.length][];
        int columnCount = 0;
        for (int i = 0; i < lines.length; i++) {
            rows[i] = lines[i].split("\t", -1);
            columnCount = Math.max(columnCount, rows[i].length);
        }

        if (columnCount <= 1) {
            return "=== Report (Text) ===\n" + data;
        }

        int[] widths = new int[columnCount];
        for (String[] row : rows) {
            for (int i = 0; i < row.length; i++) {
                String value = row[i] == null ? "" : row[i];
                widths[i] = Math.max(widths[i], value.length());
            }
        }

        StringBuilder out = new StringBuilder();
        out.append("=== Report (Text) ===").append('\n');
        appendRow(out, rows[0], widths);
        appendSeparator(out, widths);
        for (int i = 1; i < rows.length; i++) {
            appendRow(out, rows[i], widths);
        }
        return out.toString();
    }

    private void appendRow(StringBuilder out, String[] row, int[] widths) {
        for (int i = 0; i < widths.length; i++) {
            String value = i < row.length && row[i] != null ? row[i] : "";
            out.append(padRight(value, widths[i]));
            if (i < widths.length - 1) {
                out.append(" | ");
            }
        }
        out.append('\n');
    }

    private void appendSeparator(StringBuilder out, int[] widths) {
        for (int i = 0; i < widths.length; i++) {
            out.append("-".repeat(Math.max(1, widths[i])));
            if (i < widths.length - 1) {
                out.append("-+-");
            }
        }
        out.append('\n');
    }

    private String padRight(String value, int width) {
        if (value.length() >= width) {
            return value;
        }
        return value + " ".repeat(width - value.length());
    }
}
