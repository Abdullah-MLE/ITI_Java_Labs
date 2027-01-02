
package com.library.services;
import java.sql.SQLException;
import java.util.List;

import com.library.model.Item;
import com.library.model.ItemType;
import com.library.dao.ItemDao;
import com.library.dao.ItemTypeDao;
import com.library.dao.LoanDao;
import com.library.exception.*;

public class LibraryService {
   private final ItemDao itemDao=new ItemDao();
     private final LoanDao loanDao=new LoanDao();
       private final ItemTypeDao itemTypeDao=new ItemTypeDao();
   
       public  int addItem(Item item)throws InvalidInputException,SQLException{
        if(item==null){
            throw new InvalidInputException("Item is null!");
        }
        if(item.getType()==null||item.getType().isBlank()){
            throw new InvalidInputException("invalid item type!");
        }

    ItemType type=itemTypeDao.findByType(item.getType());
    if(type==null){
        throw new InvalidInputException("Invalid type!");
    }

    return itemDao.addItem(item);
   }
  



   public  boolean removeItem(int itemId)throws LoanException,ItemNotFoundException,InvalidInputException,SQLException{
    if(itemId<=0){
     throw new InvalidInputException("Invalid item id!");   
    }
    if(itemDao.findById(itemId)==null){
        throw new ItemNotFoundException("Item not found!");
    }
    if(loanDao.getBorrowedCountByItem(itemId)>0){
           throw new LoanException("Can't delete this item until return!");
    }
    return itemDao.deleteItem(itemId);
   }
  
     public Item getItemById(int id)throws ItemNotFoundException,InvalidInputException,SQLException{
     if(id<=0){
        throw new InvalidInputException("Invalid item id !");
     }
    Item item=itemDao.findById(id);
    if(item==null){
        throw new ItemNotFoundException("Item not found!");
    }
       return  item;
   }

   public  List <Item> getAllItems()throws SQLException{

   return  itemDao.getAllItems();
   }
   public  List <Item> searchItems(String title)throws InvalidInputException,SQLException{
    if(title==null||title.isBlank()){
       throw new InvalidInputException(" Search title can't be empty!");
    }
    return itemDao.searchByTitle(title);
   }

     public  boolean updateItem(Item item)throws InvalidInputException,ItemNotFoundException, SQLException{
     if(item==null){
        throw new InvalidInputException("Invalid input item!");
     }
     if(item.getId()<=0){
          throw new InvalidInputException("Can't update item without id!");
     }
      if(item.getTitle()==null ||item.getTitle().isBlank()){
        throw new InvalidInputException("Can't update item without title!");
     }
     if(item.getType()==null ||item.getType().isBlank()){
        throw new InvalidInputException("Can't update item without type!");
     }
     if(item.getTotalCopies()<=0){
        throw new InvalidInputException("Can't update item without total copies!");
     }
     
    
 
      if(itemDao.findById(item.getId())==null){
       throw new ItemNotFoundException("Item not found!");
     
     }
  
     if(itemTypeDao.findByType(item.getType())==null){
        throw new InvalidInputException("Item type not found!");
     }
        return itemDao.updateItem(item);
    }
  
}
