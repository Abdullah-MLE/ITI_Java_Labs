package library.model;

public abstract class User {

    private int id;
    private String username;
    private String password;
    private String name;
    private String phone;
    private boolean active;

    public User(int id, String username, String password, String name, String phone, boolean active) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.phone = phone;
        this.active = active;
    }

    public abstract String getRole();

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }
}
