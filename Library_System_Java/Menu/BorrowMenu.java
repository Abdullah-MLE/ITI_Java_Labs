package Menu;

import java.sql.SQLException;
import java.util.*;

import Models.*;
import Dao.*;
public class BorrowMenu {
    public BorrowMenu(User user) throws SQLException{
        Date currentDate=new Date();
        ItemDAO item=new ItemDAO();
        ItemTypeDAO itemType=new ItemTypeDAO();

        System.out.println("Choose the item you want: ");
        Scanner sc = new Scanner(System.in);
        String itemId = sc.nextLine().trim();
        Item whatwechoose=item.getItemById(Integer.parseInt(itemId));
        List<Loan> loansForUser=new LoanDAO().getLoanByUserName(user.getUsername());
        List<Loan>found=loansForUser.stream().filter(n->n.getItemId()==Integer.parseInt(itemId)).toList();
        if(!found.isEmpty()){
    System.out.println("You can not have the same item twice");
    return;
        }

        java.time.LocalDate today = java.time.LocalDate.now();
        boolean hasLateLoan = loansForUser.stream().anyMatch(loan -> {
            if (loan.getReturnDate() != null && !loan.getReturnDate().trim().isEmpty()) {
                return false;
            }

            try {
                return java.time.LocalDate.parse(loan.getDueDate()).isBefore(today);
            } catch (Exception e) {
                return false;
            }
        });
        if (hasLateLoan) {
            System.out.println("You have a late loan and cannot borrow an item.");
            return;
        }
        int period=0;
        try{
            period = itemType.getItemByType(whatwechoose.getItemType()).getLoanPeriod();

            java.time.LocalDate borrowDate = java.time.LocalDate.now();
            java.time.LocalDate dueDate = borrowDate.plusDays(period);


            LoanDAO loanDAO = new LoanDAO();
            loanDAO.addLoan(
                    borrowDate.toString(),
                    dueDate.toString(),
                    null,
                    Integer.parseInt(itemId),
                    user.getUsername());

            System.out.println("Loan created successfully.");
        }catch(Exception e){
            System.out.println("Unable to create loan: " + e.getMessage());
    }
}
}