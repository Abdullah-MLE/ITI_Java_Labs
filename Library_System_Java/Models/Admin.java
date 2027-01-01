package Models;

public class Admin extends User  {

    Admin(String username, String password, String name, String phone, String role, boolean is_active) {
        super(username, password, name, phone, role, is_active);
    }
    
}
