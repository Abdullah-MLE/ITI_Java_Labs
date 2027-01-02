package com.library.model;

public class Customer extends User {
@Override
public String getRole(){
return "CUSTOMER";
}
    
  public Customer(int id,String name,String phone,String username, String passwordHash,boolean active){
        super(id,name,phone,username,passwordHash,active);
    }

  
}