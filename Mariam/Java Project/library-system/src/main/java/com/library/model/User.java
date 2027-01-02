 package com.library.model;

public abstract class User {
private  int id;
private String name;
private String phone;
private String username;
private String passwordHash;
private boolean active;

public User(int id,String name,String phone,String username, String passwordHash,boolean active){
 this.id=id;
 this.name=name;
 this.phone=phone;
 this.username=username;
 this.passwordHash=passwordHash;
 this.active=active;
}
   
public abstract String getRole();
public int getId(){
    return  this.id;
}

//no set ->auto increament
public void setName(String name){
   this.name=name;
}

public String getName(){
    return  this.name;
}

public void setPhone(String phone){
   this.phone=phone;
}

public String getPhone(){
    return  this.phone;
}


public void setUsername(String username){
   this.username=username;
}

public String getUsername(){
    return  this.username;
}

public void setPasswordHash(String passwordHash){
   this.passwordHash=passwordHash;
}

public String getPasswordHash(){
    return  this.passwordHash;
}





public void setActive(boolean active){
   this.active=active;
}

public boolean isActive(){
    return  this.active;
}

}