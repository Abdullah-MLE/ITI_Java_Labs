package model;

public class Librarian extends User {
    public Librarian(int id, String name, String phone, String username, String passwordHash){
        super(id, name, phone, username, passwordHash);
    }
    @Override
    public String userRole(){
        return "LIBRARIAN";
    }

}
