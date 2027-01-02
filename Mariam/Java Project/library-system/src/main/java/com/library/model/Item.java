 package com.library.model;
abstract public class Item {
    private int id;
    private String title;
    private int totalCopies;

    public Item(int id,String title,int totalCopies){
       this.id=id;
       this.title=title;
       if(totalCopies<0){
        throw new IllegalArgumentException("Copies must be a positive number!");
       }
       this.totalCopies=totalCopies;
    }

    public abstract String getType();
    public int getId(){
        return this.id;
    }

    public void setTitle(String title){
        if(title==null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title can't be empty!");
        }
       this.title=title;
    }
    public String getTitle(){
        return  this.title;
    }


    public void setTotalCopies(int totalCopies){
       if(totalCopies<0){
        throw new IllegalArgumentException("Copies must be a positive number!");
       }
       this.totalCopies=totalCopies;
    }
    public int getTotalCopies(){
        return  this.totalCopies;
    }
}
