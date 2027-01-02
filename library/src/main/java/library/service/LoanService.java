package library.service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import library.dao.ItemDao;
import library.dao.ItemTypeDao;
import library.dao.LoanDao;
import library.exceptions.LibraryException;
import library.model.Item;
import library.model.ItemType;
import library.model.Loan;
import library.model.User;

public class LoanService {

    private static final int MAX_ITEMS = 3;

    private ItemDao itemDao = new ItemDao();
    private ItemTypeDao itemTypeDao = new ItemTypeDao();
    private LoanDao loanDao = new LoanDao();

    public String borrow(User customer, int itemId) throws SQLException, LibraryException {
        Item item = itemDao.findById(itemId);
        if (item == null) {
            throw new LibraryException("there is no item " + itemId + ".");
        }

        List<Loan> loans = loanDao.findOpenByCustomer(customer.getId());
        for (Loan loan : loans) {
            if (loan.isLate()) {
                throw new LibraryException("you have a late item. Return it first: " + loan.getItemTitle());
            }
        }
        for (Loan loan : loans) {
            if (loan.getItemId() == itemId) {
                throw new LibraryException("you already have this item.");
            }
        }
        if (loans.size() >= MAX_ITEMS) {
            throw new LibraryException("you already have " + MAX_ITEMS + " items.");
        }
        if (item.getAvailableCopies() < 1) {
            throw new LibraryException("there is no available copy of this item.");
        }

        ItemType itemType = itemTypeDao.findByType(item.getType());
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(itemType.getLoanDays());
        loanDao.add(itemId, customer.getId(), today, dueDate);
        return "Borrowed \"" + item.getTitle() + "\" on " + today + ". Return it by " + dueDate + ".";
    }

    public List<Loan> getCustomerLoans(User customer) throws SQLException {
        return loanDao.findOpenByCustomer(customer.getId());
    }

    public int returnItem(User customer, int itemId) throws SQLException, LibraryException {
        for (Loan loan : loanDao.findOpenByCustomer(customer.getId())) {
            if (loan.getItemId() == itemId) {
                return closeLoan(loan);
            }
        }
        throw new LibraryException("this customer does not have item " + itemId + ".");
    }

    public int returnAll(User customer) throws SQLException, LibraryException {
        List<Loan> loans = loanDao.findOpenByCustomer(customer.getId());
        if (loans.isEmpty()) {
            throw new LibraryException("this customer has no items.");
        }
        int total = 0;
        for (Loan loan : loans) {
            total = total + closeLoan(loan);
        }
        return total;
    }

    private int closeLoan(Loan loan) throws SQLException {
        ItemType itemType = itemTypeDao.findByType(loan.getItemType());
        int fine = loan.getDaysLate() * itemType.getFinePerDay();
        loanDao.markReturned(loan.getId(), LocalDate.now(), fine);
        return fine;
    }

    public List<Loan> getLateLoans() throws SQLException {
        return loanDao.findOpen().stream()
                .filter(loan -> loan.isLate())
                .collect(Collectors.toList());
    }

    public int getTotalFines() throws SQLException {
        return loanDao.findAll().stream()
                .mapToInt(loan -> loan.getFine())
                .sum();
    }

    public List<String> getMostBorrowed() throws SQLException {
        Map<Integer, Long> counts = loanDao.findAll().stream()
                .collect(Collectors.groupingBy(loan -> loan.getItemId(), Collectors.counting()));

        return itemDao.findAll().stream()
                .filter(item -> counts.containsKey(item.getId()))
                .sorted((a, b) -> Long.compare(counts.get(b.getId()), counts.get(a.getId())))
                .limit(3)
                .map(item -> item.getTitle() + " - borrowed: " + counts.get(item.getId()))
                .collect(Collectors.toList());
    }
}
