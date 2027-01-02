package com.library.dao;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import  java.sql.SQLException;

import com.library.util.DatabaseConnection;
import com.library.model.Admin;
import com.library.model.Customer;
import com.library.model.Librarian;
import com.library.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class UserDao {
     public  int addUser(User user)throws SQLException{
        String insertSql="INSERT INTO users (username,password_hash,name,phone,role,active) VALUES (?,?,?,?,?,?)";
    try(Connection conn=com.library.util.DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(insertSql,Statement.RETURN_GENERATED_KEYS);){
 //prepare stmt for execution
    
    
    stmt.setString(1, user.getUsername());
    stmt.setString(2, user.getPasswordHash());
    stmt.setString(3, user.getName());
    stmt.setString(4, user.getPhone());
    stmt.setString(5, user.getRole());
    stmt.setBoolean(6, user.isActive());
    int affectedRow=stmt.executeUpdate();
    if(affectedRow==0){
        throw new SQLException("Creation failed!");
    }
    //resulltset obj let you read data returned from db
    try(ResultSet rs=stmt.getGeneratedKeys()){
        if(rs.next()){
            return rs.getInt(1);
        }
    }
    throw new SQLException("Creation failed,No ID obtained!");


    }
    }

   public User findByUsername(String username)throws SQLException{
      String findSql="SELECT * FROM users WHERE username=?";
    try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(findSql);){
    //prepare stmt for execution
    
    stmt.setString(1,username);
    try(ResultSet result=stmt.executeQuery();){
    User user;
    if(result.next()){
     String name=result.getString("name");
     String phone=result.getString("phone");
     String username2=result.getString("username");
     String password=result.getString("password_hash");
     boolean active=result.getBoolean("active");
     int id=result.getInt("id");
     String role=result.getString("role");
  
     if(role.equals("CUSTOMER")){
        user=new Customer(id, name, phone, username2, password, active);
     }else if(role.equals("ADMIN")){
        user=new Admin(id, name, phone, username2, password,active );
     }else{
        user=new Librarian(id, name, phone, username2, password, active);
     }

    }else{
        return null;
    }
    //resulltset obj let you read data returned from db
    
     return  user;


    }}
}

public User findById(int id)throws SQLException{
 String findSql="SELECT * FROM users WHERE id=?";
    try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(findSql);){
    //prepare stmt for execution
    
    stmt.setInt(1,id);
    try(ResultSet result=stmt.executeQuery();){
    User user;
    if(result.next()){
     String name=result.getString("name");
     String phone=result.getString("phone");
     String username2=result.getString("username");
     String password=result.getString("password_hash");
     boolean active=result.getBoolean("active");
     int userId=result.getInt("id");
     String role=result.getString("role");
  
     if(role.equals("CUSTOMER")){
        user=new Customer(userId, name, phone, username2, password, active);
     }else if(role.equals("ADMIN")){
        user=new Admin(userId, name, phone, username2, password,active );
     }else{
        user=new Librarian(userId, name, phone, username2, password, active);
     }

    }else{
        return null;
    }
    //resulltset obj let you read data returned from db
    
     return  user;


    }}
}

 public User findByPhone(String mainPhone)throws SQLException{
      String findSql="SELECT * FROM users WHERE phone=?";
    try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(findSql);){
    //prepare stmt for execution
    
    stmt.setString(1,mainPhone);
    try(ResultSet result=stmt.executeQuery();){
    User user;
    if(result.next()){
     String name=result.getString("name");
     String phone=result.getString("phone");
     String username2=result.getString("username");
     String password=result.getString("password_hash");
     boolean active=result.getBoolean("active");
     int id=result.getInt("id");
     String role=result.getString("role");
  
     if(role.equals("CUSTOMER")){
        user=new Customer(id, name, phone, username2, password, active);
     }else if(role.equals("ADMIN")){
        user=new Admin(id, name, phone, username2, password,active );
     }else{
        user=new Librarian(id, name, phone, username2, password, active);
     }

    }else{
        return null;
    }
    //resulltset obj let you read data returned from db
    
     return  user;


    }}
}

public List <User> getAllUsers()throws SQLException{
 List <User> users=new  ArrayList<>();
 String selectSql="SELECT * FROM users";

 try(Connection conn=DatabaseConnection.getConnection();
 PreparedStatement stmt=conn.prepareStatement(selectSql);){
    try( ResultSet results=stmt.executeQuery();){


 while(results.next()){
     String name=results.getString("name");
     String phone=results.getString("phone");
     String username2=results.getString("username");
     String password=results.getString("password_hash");
     boolean active=results.getBoolean("active");
     int userId=results.getInt("id");
     String role=results.getString("role");
     User user;
     if(role.equals("CUSTOMER")){
        user=new Customer(userId, name, phone, username2, password, active);
     }else if(role.equals("ADMIN")){
        user=new Admin(userId, name, phone, username2, password,active );
     }else{
        user=new Librarian(userId, name, phone, username2, password, active);
     }

     users.add(user);
    
 }
 }
 return users;
}
}
public List <User> searchUsers(String mainName)throws SQLException{
    String selectSql="SELECT * FROM users WHERE name LIKE ? OR username LIKE ?";
    List <User> users=new  ArrayList<>();
  String pattern="%"+mainName+"%";
 try(Connection conn=DatabaseConnection.getConnection();
 PreparedStatement stmt=conn.prepareStatement(selectSql);){
    stmt.setString(1, pattern);
    stmt.setString(2, pattern);
    try( ResultSet result=stmt.executeQuery();){
    User user;
    while(result.next()){
     String name=result.getString("name");
     String phone=result.getString("phone");
     String username2=result.getString("username");
     String password=result.getString("password_hash");
     boolean active=result.getBoolean("active");
     int userId=result.getInt("id");
     String role=result.getString("role");
  
     if(role.equals("CUSTOMER")){
        user=new Customer(userId, name, phone, username2, password, active);
     }else if(role.equals("ADMIN")){
        user=new Admin(userId, name, phone, username2, password,active );
     }else{
        user=new Librarian(userId, name, phone, username2, password, active);
     }
        users.add(user);
    }
     
       
}
}
 
        return users;
}

public  boolean updatePassword(int id,String newHash)throws SQLException{

    String updateSql="UPDATE users SET password_hash=? WHERE id=?";

     try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(updateSql);){
   
    stmt.setString(1,newHash);
    stmt.setInt(2,id);
    int affectedRow=stmt.executeUpdate();

      return affectedRow>0;
}

}

public  boolean updateActiveStatus(int id ,boolean active)throws SQLException{

    String updateSql="UPDATE users SET active=? WHERE id=?";

     try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(updateSql);){
   
    stmt.setBoolean(1,active);
    stmt.setInt(2,id);
    int affectedRow=stmt.executeUpdate();

      return affectedRow>0;
  
}
}
}

