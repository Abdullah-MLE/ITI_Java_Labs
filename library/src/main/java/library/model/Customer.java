package library.model;

public class Customer extends User {

    public Customer(int id, String username, String password, String name, String phone, boolean active) {
        super(id, username, password, name, phone, active);
    }

    @Override
    public String getRole() {
        return "CUSTOMER";
    }
}
