package entities;

public class AuditLog {

    private int logId;
    private int userId;
    private String action;
    private String details;

    public AuditLog(int logId, int userId, String action) {
        this.logId = logId;
        this.userId = userId;
        this.action = action;
    }

    public int getLogId() {
        return logId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
