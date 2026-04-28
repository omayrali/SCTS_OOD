package entities;

public class AuditLog {

    private int id;
    private int userId;
    private String action;
    private String details;

    public AuditLog() {
        this.id = 0;
        this.userId = 0;
        this.action = "";
        this.details = "";
    }

    public AuditLog(int id, int userId, String action) {
        this.id = id;
        this.userId = userId;
        this.action = action;
    }

    public int getId() {
        return id;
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
