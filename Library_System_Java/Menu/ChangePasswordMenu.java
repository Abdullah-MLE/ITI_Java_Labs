package Menu;

import java.util.Scanner;

import Models.User;
import Dao.*;
public class ChangePasswordMenu {
    public  ChangePasswordMenu(User user){
        System.out.println("Enter the new password: ");
         Scanner scanner = new Scanner(System.in);
        String newPass=scanner.nextLine().trim();
        if(!checkPassword(newPass)){
            System.out.println("Enter a valid Password");
            return;
        }
        UserDAO userdao=new UserDAO();
        userdao.changePassword(user.getUsername(),newPass);
    }
         private boolean checkPassword(String pass){
        //checking for upper and lower case characters
        if(pass.length()<8)
            return false;
        if(!pass.matches(".*[a-z].*") ||
           !pass.matches(".*[A-Z].*") ){
            return false;
        }
        // checking for digits
        if(!pass.matches(".*\\d.*")){
            return false;
        }
        return true;
     }
}
