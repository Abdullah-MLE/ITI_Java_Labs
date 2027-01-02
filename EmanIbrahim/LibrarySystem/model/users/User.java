package model.users;

public abstract class User {
    private final int id;
    private final String username;
    private String passwordHash;
    private final String name;
    private final String phone;
    private final Role role;
    private final boolean active;

    protected User(int id, String username, String passwordHash, String name,
                   String phone, Role role, boolean active) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.name = name;
        this.phone = phone;
        this.role = role;
        this.active = active;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public Role getRole() { return role; }
    public boolean isActive() { return active; }

    @Override
    public String toString() {
        return "ID=" + id + ", name=" + name + ", username=" + username
                + ", phone=" + phone + ", role=" + role
                + ", active=" + active;
    }
}