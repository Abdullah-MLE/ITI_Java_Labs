
package com.library.model;

public class Magazine extends Item {

    public Magazine(int id,String title,int totalCopies){
     super(id, title, totalCopies);
    }
      @Override
     public  String getType(){
        return "MAGAZINE";
     }
}