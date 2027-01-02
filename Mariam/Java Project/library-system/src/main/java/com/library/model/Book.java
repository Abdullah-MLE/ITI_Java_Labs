 package com.library.model;
public class Book extends Item{
   public Book(int id,String title,int totalCopies){
     super(id, title, totalCopies);
    }
    @Override
     public  String getType(){
        return "BOOK";
     }
}
