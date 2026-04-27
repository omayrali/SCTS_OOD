package entities;

import java.util.List;
import patterns.delegation.Report;

public class SystemAdministrator extends User {

    private int accessLevel;

    public SystemAdministrator(String name, String email, String password, int accessLevel) {
        super(name, email, password);
        this.accessLevel = accessLevel;
    }

    int getAccessLevel() {
        return this.accessLevel = accessLevel;
    }

    void setAccessLevel(int accessLevel) {
        this.accessLevel = accessLevel;
    }

    void manageAccessPolicy() {
        // TODO
    }

    void manageRole(int userId, String role) {
        // TODO
    }

    void manageUsers() {
        // TODO
    }
}
