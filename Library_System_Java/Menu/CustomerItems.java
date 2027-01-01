package Menu;
import java.sql.SQLException;
import java.util.List;

import Dao.*;
import Models.Loan;
import Models.User;
public class CustomerItems {
    public CustomerItems(User user) throws SQLException{
        LoanDAO loan=new LoanDAO();
        ItemDAO item=new ItemDAO();
        List <Loan>loans=loan.getLoanByUserName(user.getUsername());
        System.out.println("You items are: ");
        loans.stream().forEach(n->{
            System.out.println(" the title: "+item.getItemById(n.getItemId()).getTitle()+"the due date: "+n.getDueDate());
        });

    }
    
}
