package com.library.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.library.model.Admin;
import com.library.model.Customer;
import com.library.model.Librarian;
import com.library.model.Loan;
import com.library.model.User;
import com.library.util.DatabaseConnection;

public class LoanDao {
    
        
public int addLoan(Loan loan)throws SQLException{
String insertSql="INSERT INTO loans (user_id,item_id,borrow_date,due_date,return_date,fine) VALUES (?,?,?,?,?,?)";
    try(Connection conn=com.library.util.DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(insertSql,Statement.RETURN_GENERATED_KEYS);){
 //prepare stmt for execution
    
    
    stmt.setInt(1, loan.getUserId());
    stmt.setInt(2, loan.getItemId());
    stmt.setDate(3, java.sql.Date.valueOf(loan.getBorrowDate()));
    stmt.setDate(4, java.sql.Date.valueOf(loan.getDueDate()));
    stmt.setNull(5, java.sql.Types.DATE);
    stmt.setBigDecimal(6, loan.getFine());
  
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

public Loan findById(int id)throws SQLException{
String findSql="SELECT * FROM loans WHERE id=?";
    try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(findSql);){
    //prepare stmt for execution
    
    stmt.setInt(1,id);
    try(ResultSet result=stmt.executeQuery();){
    Loan loan;
    if(result.next()){
     int userId=result.getInt("user_id");
     int itemId=result.getInt("item_id");
    LocalDate borrowDate = result.getDate("borrow_date").toLocalDate();
    LocalDate dueDate = result.getDate("due_date").toLocalDate();
    java.sql.Date sqlReturnDate = result.getDate("return_date");

    LocalDate returnDate = (sqlReturnDate == null)
        ? null
        : sqlReturnDate.toLocalDate();
     BigDecimal fine=result.getBigDecimal("fine");
  
    loan=new Loan(id,userId,itemId,borrowDate,dueDate,returnDate,fine);

    }else{
        return null;
    }
    //resulltset obj let you read data returned from db
    
     return  loan;


    }}
}

public List <Loan> getActiveLoansByUser(int mainUserId)throws SQLException{
List <Loan> loans=new ArrayList<>();
String selectSql="SELECT * FROM loans where user_id=? AND return_date is NULL ";

try(Connection conn=DatabaseConnection.getConnection();
PreparedStatement stmt=conn.prepareStatement(selectSql);){
    stmt.setInt(1, mainUserId);
    try(ResultSet result=stmt.executeQuery();){
     while(result.next()){
         int loanId=result.getInt("id");
         int userId=result.getInt("user_id");
            int itemId=result.getInt("item_id");
            LocalDate borrowDate = result.getDate("borrow_date").toLocalDate();
            LocalDate dueDate = result.getDate("due_date").toLocalDate();
            java.sql.Date sqlReturnDate = result.getDate("return_date");

            LocalDate returnDate = (sqlReturnDate == null)
                ? null
                : sqlReturnDate.toLocalDate();
            BigDecimal fine=result.getBigDecimal("fine");
  
    Loan loan=new Loan(loanId,userId,itemId,borrowDate,dueDate,returnDate,fine);
    loans.add(loan);
     }
    }
}

return loans;
}


public  List <Loan> getAllActiveLoans()throws SQLException{
List <Loan> loans=new ArrayList<>();
String selectSql="SELECT * FROM loans WHERE return_date is NULL ";

try(Connection conn=DatabaseConnection.getConnection();
PreparedStatement stmt=conn.prepareStatement(selectSql);){
   
    try(ResultSet result=stmt.executeQuery();){
     while(result.next()){
         int loanId=result.getInt("id");
         int userId=result.getInt("user_id");
            int itemId=result.getInt("item_id");
            LocalDate borrowDate = result.getDate("borrow_date").toLocalDate();
            LocalDate dueDate = result.getDate("due_date").toLocalDate();
            java.sql.Date sqlReturnDate = result.getDate("return_date");

            LocalDate returnDate = (sqlReturnDate == null)
                ? null
                : sqlReturnDate.toLocalDate();  //i know  i can remove this but to be consistent with other methodes
            BigDecimal fine=result.getBigDecimal("fine");
  
    Loan loan=new Loan(loanId,userId,itemId,borrowDate,dueDate,returnDate,fine);
    loans.add(loan);
     }
    }
}

return loans;
}


public boolean returnLoan(int loanId,LocalDate returnDate,BigDecimal fine) throws SQLException{

     String updateSql="UPDATE loans SET return_date=?,fine=? WHERE id=? And return_date IS NULL";

     try(Connection conn=DatabaseConnection.getConnection();
    PreparedStatement stmt=conn.prepareStatement(updateSql);){
   
    stmt.setDate(1,java.sql.Date.valueOf(returnDate));
    stmt.setBigDecimal(2,fine);
    stmt.setInt(3,loanId);

    int affectedRow=stmt.executeUpdate();

      return affectedRow>0;
}
}

public   List <Loan> getOverDueLoans()throws SQLException{
List <Loan> loans=new ArrayList<>();
String selectSql="SELECT * FROM loans WHERE return_date is NULL AND due_date<? ";

try(Connection conn=DatabaseConnection.getConnection();
PreparedStatement stmt=conn.prepareStatement(selectSql);){
    stmt.setDate(1,java.sql.Date.valueOf(LocalDate.now()) );
    try(ResultSet result=stmt.executeQuery();){
     while(result.next()){
         int loanId=result.getInt("id");
         int userId=result.getInt("user_id");
            int itemId=result.getInt("item_id");
            LocalDate borrowDate = result.getDate("borrow_date").toLocalDate();
            LocalDate dueDate = result.getDate("due_date").toLocalDate();
            java.sql.Date sqlReturnDate = result.getDate("return_date");

            LocalDate returnDate = (sqlReturnDate == null)
                ? null
                : sqlReturnDate.toLocalDate();  //i know  i can remove this but to be consistent with other methodes
            BigDecimal fine=result.getBigDecimal("fine");
  
    Loan loan=new Loan(loanId,userId,itemId,borrowDate,dueDate,returnDate,fine);
    loans.add(loan);
     }
    }
}

return loans;
}

public int getBorrowedCountByItem(int itemId) throws SQLException{

String selectSql="SELECT Count(*) FROM loans WHERE item_id=? AND return_date IS NULL ";

try(Connection conn=DatabaseConnection.getConnection();
PreparedStatement stmt=conn.prepareStatement(selectSql);){
    stmt.setInt(1,itemId);
  try( ResultSet result=stmt.executeQuery();){
      
    if(result.next()){
        return result.getInt(1);
    }
  } 
    
}
return 0;

}

public  BigDecimal getTotalFines()throws SQLException{

String selectSql="SELECT COALESCE(SUM(fine),0.00) FROM loans  ";

try(Connection conn=DatabaseConnection.getConnection();
PreparedStatement stmt=conn.prepareStatement(selectSql);){
  
  try( ResultSet result=stmt.executeQuery();){
      
    if(result.next()){
        return result.getBigDecimal(1);
    }
  } 
    
}
return BigDecimal.ZERO;

}
}
