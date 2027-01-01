package Menu;

import java.util.Scanner;

import Dao.UserDAO;

public class AddNewUser {
    public AddNewUser(String role){
            while (true) {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a name: ");
        String name = sc.nextLine();

        System.out.println("Enter a phone: ");
        String phone = sc.nextLine();
        if (!checkPhoneNumber(phone)) {
            System.out.println("Enter a valid phone number");
            return;
        }

        System.out.println("Enter a username: ");
        String username = sc.nextLine();

        System.out.println("Enter a password: ");
        String password = sc.nextLine();
        if (!checkPassword(password)) {
            System.out.println("Enter a valid Password");
            return;
        }

        UserDAO userDAO = new UserDAO();
        if (userDAO.getUserByUserName(username) != null) {
            System.out.println("The username already exists");
            return;
        }

        userDAO.addNewUser(username, password, name, phone, role, true);
        System.out.println("User added successfully");
        break;
    }
    }

    private boolean checkPassword(String password) {
        return password != null && password.length() >= 8
            && password.matches(".*[a-z].*")
            && password.matches(".*[A-Z].*")
            && password.matches(".*\\d.*");
    }

    private boolean checkPhoneNumber(String phone) {
        return phone != null && phone.matches("\\+?[0-9]{10,15}");
    }
}
