package entities;

public class Notification {
    private int notificationId;
    private int userId;
    private String message;
    private boolean seen;

    public Notification(int notificationId, int userId, String message, boolean seen) {
        this.notificationId = notificationId;
        this.userId = userId;
        this.message = message;
        this.seen = seen;
    }

    public int getNotificationId() { return notificationId; }
    public int getUserId() { return userId; }
    public String getMessage() { return message; }
    public boolean isSeen() { return seen; }
}
