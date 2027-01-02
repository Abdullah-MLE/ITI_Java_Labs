package com.library.model;


public class Admin extends User {
  @Override
public String getRole(){
return "ADMIN";
}
    
    public Admin(int id,String name,String phone,String username, String passwordHash,boolean active){
        super(id,name,phone,username,passwordHash,active);
    }

}