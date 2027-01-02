
package com.library.services;
import com.library.exception.*;
import com.library.model.Item;
import com.library.model.ItemType;
import com.library.model.Loan;
import com.library.model.User;

import java.math.BigDecimal;
import  java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import com.library.dao.ItemDao;
import com.library.dao.ItemTypeDao;
import com.library.dao.LoanDao;
import com.library.dao.UserDao;

public class LoanService {
     private final ItemDao itemDao=new ItemDao();
     private final LoanDao loanDao=new LoanDao();
       private final ItemTypeDao itemTypeDao=new ItemTypeDao();
   private  final UserDao userDao=new UserDao();

public  int borrowItem(int userId,int itemId)throws SQLException,LoanException,ItemNotFoundException,InvalidInputException,UserNotFoundException{
if(userId<=0 || itemId<=0){
    throw new InvalidInputException("Invalid input!");

}
User user=userDao.findById(userId);
Item item=itemDao.findById(itemId);
if(user==null){
 throw new UserNotFoundException("User not found");

}
if(!user.isActive()){
throw new InvalidInputException("Inactive user!");
}

if(item==null){
 throw new ItemNotFoundException("Item not found");
 
}

List <Loan> userLoans=loanDao.getActiveLoansByUser(userId);

for(Loan loan : userLoans){
    if(loan.getDueDate().isBefore(LocalDate.now())){
       throw new  LoanException("overdue loan!");
    }
}
if(userLoans.size()>=3){
    throw new LoanException("Maximum active loan reached!");
}
if(itemDao.getAvaliableCopies(itemId)<=0){
    throw new LoanException("No enough copies");
}
ItemType type= itemTypeDao.findByType(item.getType());
if(type==null){
   throw new InvalidInputException("Invalid input type!");
}
LocalDate borrowDate=LocalDate.now();
LocalDate due=borrowDate.plusDays(type.getLoanDays());
Loan loan=new Loan(0, userId, itemId, borrowDate, due, null, BigDecimal.ZERO);
return loanDao.addLoan(loan);
}


public  boolean returnItem(int userId ,int loanId)throws LoanException, InvalidInputException,SQLException{
    if(loanId<=0){
          throw new InvalidInputException("Invalid loanId!");
    }
     Loan loan=loanDao.findById(loanId);
    if(loan==null){
      throw new LoanException("Loan can't be null!");
    }
    if(loan.getUserId()!=userId){
        throw new LoanException("Can't return other user loan!");
    }
    
    if(loan.isReturned()){
         throw new LoanException("Loan is already returned!");
    }
    Item item=itemDao.findById(loan.getItemId());
    if(item==null){
        throw new InvalidInputException("Invalid loan item!");
    }
        ItemType type=itemTypeDao.findByType(item.getType());

      if(type==null){
        throw new InvalidInputException("Invalid loan item type!");
    }
    LocalDate returnDate=LocalDate.now();
    BigDecimal fine=calculateFine(loan, type.getFinePerDay(), returnDate);
    boolean returned=loanDao.returnLoan(loanId, returnDate, fine);
   if(!returned){
       throw new LoanException("Return failed!");
   }
    return true;
    
}
public List <Loan>  getActiveLoansByUser(int userId)throws UserNotFoundException, InvalidInputException, SQLException{
    if(userId<=0){
         throw new InvalidInputException("iNVALID USERiD!");
    }
    if(userDao.findById(userId)==null){
        throw new UserNotFoundException("User not found!");

    }
    return loanDao.getActiveLoansByUser(userId);
}

public   List <Loan> getAllActiveLoans()throws  SQLException{
return loanDao.getAllActiveLoans();
}

public  List <Loan> getOverDueLoans()throws SQLException{
return loanDao.getOverDueLoans();
}

public  BigDecimal calculateFine(Loan loan,BigDecimal finPerDay,LocalDate returnDate)throws InvalidInputException, LoanException{
   if(loan==null|| finPerDay==null||returnDate==null){
   throw new InvalidInputException("Invalid input!");
   }
   if(finPerDay.compareTo(BigDecimal.ZERO)<0){
        throw new  InvalidInputException("invalid fine per day!");
   }
   long overdueDays=ChronoUnit.DAYS.between(loan.getDueDate(), returnDate);
   if(overdueDays<=0){
    return BigDecimal.ZERO;
   }
   
    return finPerDay.multiply(BigDecimal.valueOf(overdueDays));
}
}
