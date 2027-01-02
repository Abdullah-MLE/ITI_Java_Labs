package library.service;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;
import library.dao.LoanDao;
import library.dao.UserDao;
import library.exceptions.LibraryException;
import library.model.Admin;
import library.model.Customer;
import library.model.Librarian;
import library.model.User;

public class UserService {

    private UserDao userDao = new UserDao();
    private LoanDao loanDao = new LoanDao();

    public boolean hasNoUsers() throws SQLException {
        return userDao.findAll().isEmpty();
    }

    public User login(String username, String password) throws SQLException, LibraryException {
        User user = userDao.findByUsername(username);
        if (user == null) {
            return null;
        }
        if (!user.getPassword().equals(password)) {
            return null;
        }
        if (!user.isActive()) {
            throw new LibraryException("this account is not active. Please ask an admin.");
        }
        return user;
    }

    public void addCustomer(String name, String phone, String username, String password)
            throws SQLException, LibraryException {
        checkNewUser(name, phone, username, password);
        userDao.add(new Customer(0, username, password, name, phone, true));
    }

    public void addLibrarian(String name, String phone, String username, String password)
            throws SQLException, LibraryException {
        checkNewUser(name, phone, username, password);
        userDao.add(new Librarian(0, username, password, name, phone, true));
    }

    public void addAdmin(String name, String phone, String username, String password)
            throws SQLException, LibraryException {
        checkNewUser(name, phone, username, password);
        userDao.add(new Admin(0, username, password, name, phone, true));
    }

    public List<User> getAll() throws SQLException {
        return userDao.findAll();
    }

    public List<User> searchByName(String text) throws SQLException {
        String small = text.toLowerCase();
        return userDao.findAll().stream()
                .filter(user -> user.getName().toLowerCase().contains(small))
                .collect(Collectors.toList());
    }

    public User findCustomer(String username) throws SQLException, LibraryException {
        User user = userDao.findByUsername(username);
        if (user == null || !user.getRole().equals("CUSTOMER")) {
            throw new LibraryException("there is no customer with the username " + username + ".");
        }
        return user;
    }

    public void changePassword(User user, String oldPassword, String newPassword)
            throws SQLException, LibraryException {
        if (!user.getPassword().equals(oldPassword)) {
            throw new LibraryException("the old password is wrong.");
        }
        checkPassword(newPassword);
        userDao.updatePassword(user.getId(), newPassword);
        user.setPassword(newPassword);
    }

    public void resetPassword(int userId, String newPassword) throws SQLException, LibraryException {
        findById(userId);
        checkPassword(newPassword);
        userDao.updatePassword(userId, newPassword);
    }

    public void deactivate(int userId, User admin) throws SQLException, LibraryException {
        User user = findById(userId);
        if (user.getId() == admin.getId()) {
            throw new LibraryException("you cannot deactivate yourself.");
        }
        if (!user.isActive()) {
            throw new LibraryException("this user is already inactive.");
        }
        if (!loanDao.findOpenByCustomer(userId).isEmpty()) {
            throw new LibraryException("this customer still has items.");
        }
        userDao.updateActive(userId, false);
    }

    public void activate(int userId) throws SQLException, LibraryException {
        User user = findById(userId);
        if (user.isActive()) {
            throw new LibraryException("this user is already active.");
        }
        userDao.updateActive(userId, true);
    }

    private User findById(int id) throws SQLException, LibraryException {
        User user = userDao.findById(id);
        if (user == null) {
            throw new LibraryException("there is no user " + id + ".");
        }
        return user;
    }

    private void checkNewUser(String name, String phone, String username, String password)
            throws SQLException, LibraryException {
        if (name.isEmpty() || name.length() > 100) {
            throw new LibraryException("the name must have 1 to 100 characters.");
        }

        if (!phone.matches("[0-9]{7,15}")) {
            throw new LibraryException("the phone must have 7 to 15 digits only.");
        }
        if (username.isEmpty() || username.length() > 30) {
            throw new LibraryException("the username must have 1 to 30 characters.");
        }
        checkPassword(password);
        if (userDao.findByUsername(username) != null) {
            throw new LibraryException("this username is already used.");
        }
        if (userDao.findByPhone(phone) != null) {
            throw new LibraryException("this phone is already used.");
        }
    }

    private void checkPassword(String password) throws LibraryException {
        if (password.length() < 8) {
            throw new LibraryException("the password must have at least 8 characters.");
        }
    }
}
