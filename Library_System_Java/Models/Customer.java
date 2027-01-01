package Models;

public class Customer extends User {

    Customer(String username, String password, String name, String phone, String role, boolean is_active) {
        super(username, password, name, phone, role, is_active);
    }
    
}
