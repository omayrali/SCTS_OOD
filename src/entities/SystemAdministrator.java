package entities;

public class SystemAdministrator extends User {

    private int accessLevel;

    public SystemAdministrator() {
        super();
        this.accessLevel = 0;
    }

    public SystemAdministrator(String name, String email, String password, int accessLevel) {
        super(name, email, password);
        this.accessLevel = accessLevel;
    }

    public int getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(int accessLevel) {
        this.accessLevel = accessLevel;
    }

    public void manageAccessPolicy() {
        System.out.println(accessLevel);
    }

    public void manageRole(int userId, String role) {
        System.out.println(userId + " " + role);
    }

    public void manageUsers() {
        System.out.println(accessLevel);
    }
}
