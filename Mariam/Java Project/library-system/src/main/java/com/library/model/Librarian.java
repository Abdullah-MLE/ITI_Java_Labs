package com.library.model;


public class Librarian extends User {

     public Librarian(int id,String name,String phone,String username, String passwordHash,boolean active){
        super(id,name,phone,username,passwordHash,active);
    }
@Override
public String getRole(){
return "LIBRARIAN";
}


       
}