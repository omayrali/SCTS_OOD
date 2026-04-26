package patterns.delegation;

public class TextFormatter implements ReportFormatter {

    @Override
    public String format(String data) {
        String safe = data == null ? "" : data;
        return "=== Report (Text) ===\n" + safe;
    }
}
