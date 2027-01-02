package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import com.library.model.Book;
import com.library.model.DVD;
import com.library.model.Item;
import com.library.model.ItemType;
import com.library.model.Magazine;
import com.library.util.DatabaseConnection;

public class ItemTypeDao {

  public ItemType findByType(String mainType)throws SQLException{
   
String findSql="SELECT * FROM item_types WHERE type=?";
    try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(findSql);){
    //prepare stmt for execution
    
    stmt.setString(1,mainType);
    try(ResultSet results=stmt.executeQuery();){
    ItemType itemType;
    if(results.next()){
       String type=results.getString("type");
     int loanDays=results.getInt("loan_days");
   
     BigDecimal finePerDay=results.getBigDecimal("fine_per_day");
     
     itemType=new ItemType(type,loanDays,finePerDay);
     
      
    }else{
        return null;
    }
   
    
     return  itemType;


    }}
}

public List <ItemType> getAllItemTypes()throws SQLException{
 List <ItemType> itemTypes=new  ArrayList<>();
 String selectSql="SELECT * FROM item_types";

 try(Connection conn=DatabaseConnection.getConnection();
 PreparedStatement stmt=conn.prepareStatement(selectSql);){
    try( ResultSet results=stmt.executeQuery();){

 ItemType itemType;
 while(results.next()){
    String type=results.getString("type");
     int loanDays=results.getInt("loan_days");
   
     BigDecimal finePerDay=results.getBigDecimal("fine_per_day");
     
     itemType=new ItemType(type,loanDays,finePerDay);
     
     itemTypes.add(itemType);
    
 }
 }
 return itemTypes;
}
}

public  boolean updateLoanDays(String type,int loanDays)throws SQLException{
String updateSql="UPDATE item_types SET loan_days=? WHERE type=?";

     try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(updateSql);){
   
    stmt.setInt(1,loanDays);
    stmt.setString(2,type);
    int affectedRow=stmt.executeUpdate();

      return affectedRow>0;
}
}

public  boolean updateFinePerDay(String type,BigDecimal finePerDay)throws SQLException{
String updateSql="UPDATE item_types SET fine_per_day=? WHERE type=?";

     try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(updateSql);){
   
    stmt.setBigDecimal(1,finePerDay);
    stmt.setString(2,type);
    int affectedRow=stmt.executeUpdate();

      return affectedRow>0;
}
}


}
