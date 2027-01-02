package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.library.model.Admin;
import com.library.model.Book;
import com.library.model.Customer;
import com.library.model.DVD;
import com.library.model.Item;
import com.library.model.Librarian;
import com.library.model.Magazine;
import com.library.model.User;
import com.library.util.DatabaseConnection;

import  java.sql.Statement;
import java.util.ArrayList;
import java.util.List;;
public class ItemDao {
    
public int addItem(Item item)throws SQLException{
String insertSql="INSERT INTO items (title,type,total_copies) VALUES (?,?,?)";
    try(Connection conn=com.library.util.DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(insertSql,Statement.RETURN_GENERATED_KEYS);){
 //prepare stmt for execution
    
    
    stmt.setString(1, item.getTitle());
    stmt.setString(2, item.getType());
    stmt.setInt(3, item.getTotalCopies());
  
    int affectedRow=stmt.executeUpdate();
    if(affectedRow!=1){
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



public Item findById(int id)throws SQLException{
String findSql="SELECT * FROM items WHERE id=?";
    try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(findSql);){
    //prepare stmt for execution
    
    stmt.setInt(1,id);
    try(ResultSet result=stmt.executeQuery();){
    Item item;
    if(result.next()){
     int itemId=result.getInt("id");
     String title=result.getString("title");
     String type=result.getString("type");
     int totalCopies=result.getInt("total_copies");

  
     if(type.equals("BOOK")){
        item=new Book(itemId,title,totalCopies);
     }else if(type.equals("MAGAZINE")){
        item=new Magazine(itemId,title,totalCopies);
     }else if(type.equals("DVD")){
        item=new DVD(itemId,title,totalCopies);
     }else{
        throw new SQLException("Selection is failed!");
     }

    }else{
        return null;
    }
   
    
     return  item;


    }}
}


public  List <Item> getAllItems()throws SQLException{
 List <Item> items=new  ArrayList<>();
 String selectSql="SELECT * FROM items";

 try(Connection conn=DatabaseConnection.getConnection();
 PreparedStatement stmt=conn.prepareStatement(selectSql);){
    try( ResultSet results=stmt.executeQuery();){


 while(results.next()){
    int itemId=results.getInt("id");
     String title=results.getString("title");
     String type=results.getString("type");
     int totalCopies=results.getInt("total_copies");
      Item item;
   if(type.equals("BOOK")){
        item=new Book(itemId,title,totalCopies);
     }else if(type.equals("MAGAZINE")){
        item=new Magazine(itemId,title,totalCopies);
     }else if(type.equals("DVD")){
        item=new DVD(itemId,title,totalCopies);
     }else{
        throw new SQLException("Unknown item type!"+type);
     }

     items.add(item);
    
 }
 }
 return items;
}
}

public List <Item> searchByTitle(String mainTitle) throws SQLException{
    String selectSql="SELECT * FROM items WHERE title LIKE ? ";
    List <Item> items=new  ArrayList<>();
  String pattern="%"+mainTitle+"%";
 try(Connection conn=DatabaseConnection.getConnection();
 PreparedStatement stmt=conn.prepareStatement(selectSql);){
    stmt.setString(1, pattern);
  
    try( ResultSet results=stmt.executeQuery();){
      
    while(results.next()){
   int itemId=results.getInt("id");
     String title=results.getString("title");
     String type=results.getString("type");
     int totalCopies=results.getInt("total_copies");
      Item item;
   if(type.equals("BOOK")){
        item=new Book(itemId,title,totalCopies);
     }else if(type.equals("MAGAZINE")){
        item=new Magazine(itemId,title,totalCopies);
     }else if(type.equals("DVD")){
        item=new DVD(itemId,title,totalCopies);
     }else{
        throw new SQLException("Unknown item type!"+type);
     }

     items.add(item);
     
       
}
}
 
        return items;
 }
}
public  boolean updateItem(Item item)throws SQLException{
 String updateSql="UPDATE items SET title=?,type=?,total_copies=? WHERE id=?";

     try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(updateSql);){
   stmt.setString(1,item.getTitle());
   stmt.setString(2,item.getType());
    stmt.setInt(3,item.getTotalCopies());
    stmt.setInt(4,item.getId());
    int affectedRow=stmt.executeUpdate();

      return affectedRow>0;
}
}

public  boolean updateTotalCopies(int id,int newTotalCopies)throws SQLException{
 String updateSql="UPDATE items SET total_copies=? WHERE id=?";

     try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(updateSql);){
   
    stmt.setInt(1,newTotalCopies);
    stmt.setInt(2,id);
    int affectedRow=stmt.executeUpdate();

      return affectedRow>0;
}
}



public  int getAvaliableCopies(int itemId)throws SQLException{

 String selectSql="SELECT total_copies, (SELECT COUNT(*) FROM loans WHERE item_id=items.id AND return_date IS NULL) AS borrowed FROM items WHERE id=?";

 try(Connection conn=DatabaseConnection.getConnection();
 PreparedStatement stmt=conn.prepareStatement(selectSql);){
    stmt.setInt(1, itemId);
    try( ResultSet result=stmt.executeQuery();){


if(result.next()){ 
    
     int borrowed=result.getInt("borrowed");
     int totalCopies=result.getInt("total_copies");
    
 return totalCopies-borrowed;
    
 }
 }

}
return  -1;
}

public boolean deleteItem(int itemId)throws SQLException{
 String deleteSql="DELETE FROM items WHERE id=? AND NOT EXISTS(SELECT 1 FROM loans WHERE loans.item_id=items.id)";

     try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(deleteSql);){
   
    stmt.setInt(1,itemId);
    int affectedRow=stmt.executeUpdate();

      return affectedRow>0;
}
}


}
