package entities;

public abstract class User {

    private int userId;
    private String name;
    private String email;
    private String password;

    public User(String name, String email, String password) {
        this.email = email;
        this.name = name;
        this.password = password;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean login(String email, String password) {
        if (email == null || password == null) {
            return false;
        }

        if (email.equals(this.email) && password.equals(this.password)) {
            return true;
        }
        return false;
    }

    public void logout() {

    }

}
