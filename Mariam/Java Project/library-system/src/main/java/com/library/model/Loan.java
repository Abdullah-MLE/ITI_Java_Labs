package com.library.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Loan {
    
    private int id;
    private int userId;
    private int itemId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BigDecimal fine;

    public  Loan(int id,int userId,int itemId,LocalDate borrowDate,LocalDate dueDate,LocalDate returnDate,BigDecimal fine){
        this.id=id;
        this.userId=userId;
        this.itemId=itemId;
        this.borrowDate=borrowDate;
        this.dueDate=dueDate;
        this.returnDate=returnDate;
        setFine(fine);
    }
     public  int getId(){
        return this.id;
     }
    public  void setUserId(int userId){
      this.userId=userId;
    }


    public  int getUserId(){
        return this.userId;
     }
    public  void setItemId(int itemId){
      this.itemId=itemId;
    }

    public  int getItemId(){
        return this.itemId;
     }
     //not needed
    // public  void setBorrowDate(LocalDate borrowDate){
    //   this.borrowDate=borrowDate;
    // }
    public LocalDate getBorrowDate(){
        return this.borrowDate;
     }
    // public  void setDueDate(LocalDate dueDate){
    //   this.dueDate=dueDate;
    // }
    public  LocalDate getDueDate(){
        return this.dueDate;
     }
    public  void setReturnDate(LocalDate returnDate){
      this.returnDate=returnDate;
    }
    public  LocalDate getReturnDate(){
        return this.returnDate;
     }
    public  void setFine(BigDecimal fine){
        if(fine==null || fine.compareTo(BigDecimal.ZERO)<0){
          throw new IllegalArgumentException("Fine can't be negative!");
        }
      this.fine=fine;
    }
    public BigDecimal getFine(){
        return this.fine;
     }

     public  boolean isReturned(){
       return returnDate!=null;
     }
  
}
