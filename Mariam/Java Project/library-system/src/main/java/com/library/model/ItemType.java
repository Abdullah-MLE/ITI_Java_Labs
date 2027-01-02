package com.library.model;

import java.math.BigDecimal;

public class ItemType {
    private String type;
    private int loanDays;
    private BigDecimal finePerDay;

    public  ItemType(String type,int loanDays,BigDecimal finePerDay){
       //to avoid redundunt validation
      setType(type);
      setLoanDays(loanDays);
      setFinePerDay(finePerDay);
    }
    
    public void setType(String type){
        if(type==null||type.trim().isBlank()){
         throw new IllegalArgumentException("Type can't empty!");
       }
        
        this.type=type;
    }

    public String getType(){
        return this.type;
    }

       public void setLoanDays(int loanDays){
        if(loanDays<=0){
         throw new IllegalArgumentException("Type can't empty!");
       }
        
        this.loanDays=loanDays;
    }

    public int getLoanDays(){
        return this.loanDays;
    }


     public void setFinePerDay(BigDecimal finePerDay){
        if(finePerDay==null||finePerDay.compareTo(BigDecimal.ZERO)<0  ){
         throw new IllegalArgumentException("Type can't be empty!");
       }
        
        this.finePerDay=finePerDay;
    }

    public BigDecimal getFinePerDay(){
        return this.finePerDay;
    }


}
