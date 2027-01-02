package model.users;

public class Customer extends User {
    public Customer(int id, String username, String passwordHash, String name, String phone, boolean active) {
        super(id, username, passwordHash, name, phone, Role.CUSTOMER, active);
    }
}