package model;

public abstract class User {
  private int id;
  private String name;
  private String phone;
  private String username;
  private String passwordHash;
  private boolean active;

  public User(int id, String name, String phone, String username, String passwordHash) {
    this.id = id;
    this.name = name;
    this.phone = phone;
    this.username = username;
    this.passwordHash = passwordHash;
    this.active = true;
  }

  // Getters

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getPhone() {
    return phone;
  }

  public String getUsername() {
    return username;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public boolean isActive() {
    return active;
  }

  // Setters

  public void setName(String name) {
    this.name = name;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public void setPasswordHash(String passwordHash) {
    this.passwordHash = passwordHash;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  public abstract String userRole();

}
