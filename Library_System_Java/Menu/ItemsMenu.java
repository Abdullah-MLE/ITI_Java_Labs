package Menu;
import Dao.ItemDAO;
import Models.Item;

import java.util.*;
public class ItemsMenu {
    public ItemsMenu(){
        ItemDAO itemdao=new ItemDAO();
        ArrayList<Item>items=itemdao.getItems();
         System.out.println("The available Items are: ");
        items.stream().forEach(n->{
            System.out.println(" "+n.getTitle()+" "+n.getNumberOfCopies());
        });
    }
}
