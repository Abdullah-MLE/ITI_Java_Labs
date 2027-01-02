package model;

public class Admin extends User {
    public Admin(int id, String name, String phone, String username, String passwordHash){
        super(id, name, phone, username, passwordHash);
    }
    @Override
    public String userRole(){
        return "ADMIN";
    }

}
