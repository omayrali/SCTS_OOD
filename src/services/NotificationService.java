package services;

import database.NotificationDB;
import main.Session;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class NotificationService {

    public static void checkAndShow() {
        NotificationDB ndb = new NotificationDB(Session.db);
        ResultSet rs = ndb.getUnseenByUser(Session.userId);
        ArrayList<String> messages = new ArrayList<>();
        try {
            while (rs != null && rs.next()) {
                messages.add(rs.getString("message"));
            }
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        for (int i = 0; i < messages.size(); i++) {
            JOptionPane.showMessageDialog(null, messages.get(i));
        }
        if (!messages.isEmpty()) {
            ndb.markAllSeenForUser(Session.userId);
        }
    }
}
