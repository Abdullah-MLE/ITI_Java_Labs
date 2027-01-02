package model;

public class Customer extends User {
    public Customer(int id, String name, String phone, String username, String passwordHash){
        super(id, name, phone, username, passwordHash);
    }
    @Override
    public String userRole(){
        return "CUSTOMER";
    }
}
