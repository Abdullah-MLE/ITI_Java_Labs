package Menu;

import java.util.Scanner;

import Dao.UserDAO;
import Models.User;

public class RegisterMenu {
     private String name;
     private String phone;
     private String username;
     private String pass;
     private String go;
     public RegisterMenu(){
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("Enter a name: ");
        Scanner sc = new Scanner(System.in);
        name = sc.nextLine();
        System.out.println("Enter a phone: ");
        phone = sc.nextLine();
        if (!checkPhoneNumber(phone)) {
            System.out.println("Enter a valid phone number");
            return;
        }
        System.out.println("Enter a username: ");
        username = sc.nextLine();
        System.out.println("Enter a  password.: ");
        pass = sc.nextLine();
        boolean finePass = checkPassword(pass);
        if (!finePass) {
            System.out.println("Enter a valid Password");
            return;
        }
        UserDAO userdao = new UserDAO();
        if (userdao.getUserByUserName(username) != null) {
            System.out.println("the username already exists");
            return;
        }
        userdao.addNewUser(
            username,pass,name,phone,"Customer",true
        );
        System.out.println("Go to Customer page [Y/N]: ");
        go = sc.nextLine();
        if (go.equalsIgnoreCase("Y")) {
            new CustomerMenu(new User(username, pass, name, phone, "Customer", finePass));
        }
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
     private boolean checkPhoneNumber(String phone){
        return phone != null && phone.matches("\\+?[0-9]{10,15}");
     }
}
