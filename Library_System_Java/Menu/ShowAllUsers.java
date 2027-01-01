package Menu;
import Dao.*;
import Models.*;
import java.util.*;
public class ShowAllUsers {
    public ShowAllUsers(){
        ArrayList <User>users=new UserDAO().getUsers();
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            users.forEach(n -> System.out.println(n.getName()));
        }
    }
}
