 package com.library.services;
import java.sql.SQLException;

import com.library.dao.UserDao;
import com.library.model.Customer;
import com.library.model.User;
import com.library.util.PasswordUtil;
import com.library.exception.AuthenticationException;
import com.library.exception.InvalidInputException;

public class AuthService {
  private final UserDao usrDao=new UserDao();
  private int failedAttempts=0;
  private boolean loginLocked=false;


  public int registerCustomer(String name,String phone,String username,String password)throws InvalidInputException,SQLException{
  if(name==null||name.isBlank()||phone==null||phone.isBlank()||username==null||username.isBlank()||password==null||password.isBlank()||password.length()<8){
     throw new  InvalidInputException("Invalid input!");
  }
 if(usrDao.findByUsername(username)!=null){
     throw new InvalidInputException("User Already exists!");
 }
  if(usrDao.findByPhone(phone)!=null){
     throw new InvalidInputException("Phone number Already exists!");
 }

 String hashPassword=PasswordUtil.hashPassword(password);
  Customer customer=new Customer(0, name, phone, username, hashPassword, true);

int newId=usrDao.addUser(customer);
return newId;
  
  }

       


   public User login(String username,String password)throws AuthenticationException,InvalidInputException,SQLException{
   if(loginLocked){
    throw new AuthenticationException("Login is locked for now!");
  
   }
   if(username==null|| username.isBlank()||password==null||password.isBlank()){
 
    throw new InvalidInputException("Enter valid Inputs!");
   }
   User user=usrDao.findByUsername(username);
   if(user==null){
    failedAttempts++;
     if(failedAttempts>=3){
        loginLocked=true;
    }
    throw new AuthenticationException("Invalid username or password!");
   }
   if(!user.isActive()){
      throw new AuthenticationException("Your acount is deactivated!");
   
   }
 String passHash=user.getPasswordHash();
  boolean checked=PasswordUtil.checkPassword(password, passHash);
  if(checked){
    failedAttempts=0;
   return user;
  }else{
    failedAttempts++;
    if(failedAttempts>=3){
        loginLocked=true;
    }
    throw new AuthenticationException("Invalid username or password!");
  }

  }
    
   public boolean changePassword(User user,String oldPassword ,String newPassword)throws InvalidInputException,SQLException,AuthenticationException{
   if(user==null||oldPassword==null||oldPassword.isBlank()||newPassword==null||newPassword.isBlank()||newPassword.length()<8){
    throw new  InvalidInputException("Invalid password update!");
   }
   if(!PasswordUtil.checkPassword( oldPassword,user.getPasswordHash())){
       throw new InvalidInputException("Invalid password!");
   }
   String newHash=PasswordUtil.hashPassword(newPassword);
    boolean exists=usrDao.updatePassword(user.getId(), newHash);
  

   if(!exists){
    throw new AuthenticationException("Invalid password!");
   }

user.setPasswordHash(newHash);
   return true;

  }
   public boolean isLoginLocked(){
      return loginLocked;
  }
}