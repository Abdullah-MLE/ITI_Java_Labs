package Menu;
import Dao.ItemDAO;
import Dao.LoanDAO;
import Dao.UserDAO;
import Models.*;

import java.sql.SQLException;
import java.util.*;
public class ShowLateItemsMenu {
    public ShowLateItemsMenu(){
        try {
            List<Loan> items = new LoanDAO().getLoans();
            java.time.LocalDate today = java.time.LocalDate.now();
            items.stream()
                .filter(loan -> loan.getDueDate() != null
                    && java.time.LocalDate.parse(loan.getDueDate().toString().substring(0, 10)).isBefore(today))
                .forEach(c -> {
                    java.time.LocalDate dueDate = java.time.LocalDate.parse(c.getDueDate().toString().substring(0, 10));
                    long daysLate = java.time.temporal.ChronoUnit.DAYS.between(dueDate, today);
                    System.out.println("the user is : " + c.getCustomerUsername() + " and the days late: " + daysLate);
                });
        } catch (SQLException e) {
            
            e.printStackTrace();
        }
        





    }
}
