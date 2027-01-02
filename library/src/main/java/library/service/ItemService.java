package library.service;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;
import library.dao.ItemDao;
import library.dao.ItemTypeDao;
import library.dao.LoanDao;
import library.exceptions.LibraryException;
import library.model.Book;
import library.model.Dvd;
import library.model.Item;
import library.model.ItemType;
import library.model.Magazine;

public class ItemService {

    private ItemDao itemDao = new ItemDao();
    private ItemTypeDao itemTypeDao = new ItemTypeDao();
    private LoanDao loanDao = new LoanDao();

    public List<Item> getAll() throws SQLException {
        return itemDao.findAll();
    }

    public List<Item> searchByTitle(String text) throws SQLException {
        String small = text.toLowerCase();
        return itemDao.findAll().stream()
                .filter(item -> item.getTitle().toLowerCase().contains(small))
                .collect(Collectors.toList());
    }

    public void add(String type, String title, int copies) throws SQLException, LibraryException {
        if (title.isEmpty() || title.length() > 200) {
            throw new LibraryException("the title must have 1 to 200 characters.");
        }
        if (copies < 1) {
            throw new LibraryException("there must be at least 1 copy.");
        }

        if (type.equals("BOOK")) {
            itemDao.add(new Book(0, title, copies, copies));
        } else if (type.equals("MAGAZINE")) {
            itemDao.add(new Magazine(0, title, copies, copies));
        } else {
            itemDao.add(new Dvd(0, title, copies, copies));
        }
    }

    public void remove(int itemId) throws SQLException, LibraryException {
        if (loanDao.wasBorrowed(itemId)) {
            throw new LibraryException("this item was borrowed before, so it cannot be removed.");
        }
        int deleted = itemDao.delete(itemId);
        if (deleted == 0) {
            throw new LibraryException("there is no item " + itemId + ".");
        }
    }

    public long countByType(String type) throws SQLException {
        return itemDao.findAll().stream()
                .filter(item -> item.getType().equals(type))
                .count();
    }

    public ItemType getItemType(String type) throws SQLException {
        return itemTypeDao.findByType(type);
    }

    public void changeItemType(String type, int loanDays, int finePerDay) throws SQLException, LibraryException {
        if (loanDays < 1 || loanDays > 365) {
            throw new LibraryException("the loan period must be from 1 to 365 days.");
        }
        if (finePerDay < 0 || finePerDay > 1000) {
            throw new LibraryException("the daily fine must be from 0 to 1000 EGP.");
        }
        itemTypeDao.update(type, loanDays, finePerDay);
    }
}
