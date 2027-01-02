 package com.library.model;
public class DVD extends Item{
    public DVD(int id,String title,int totalCopies){
     super(id, title, totalCopies);
    }
      @Override
     public  String getType(){
        return "DVD";
     }
}
