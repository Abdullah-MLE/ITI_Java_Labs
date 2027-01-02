
package com.library.services;

import com.library.dao.UserDao;
import com.library.dao.LoanDao;
import com.library.dao.ItemTypeDao;

import com.library.model.User;
import com.library.model.Admin;
import com.library.model.Librarian;
import com.library.model.Customer;
import com.library.model.ItemType;

import com.library.util.PasswordUtil;

import com.library.exception.UserNotFoundException;
import com.library.exception.InvalidInputException;

import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;

public class AdminService {

    private final UserDao userDao = new UserDao();
    private final LoanDao loanDao = new LoanDao();
    private final ItemTypeDao itemTypeDao = new ItemTypeDao();

    private void checkAdmin(User admin)
            throws InvalidInputException {

        if (!(admin instanceof Admin)) {
            throw new InvalidInputException(
                    "Only administrators can perform this operation!");
        }
    }

    public int addLibrarian(
            User admin,
            String name,
            String phone,
            String username,
            String password) throws SQLException, InvalidInputException {

        checkAdmin(admin);

        validateNewUser(name, phone, username, password);

        if (userDao.findByUsername(username) != null) {
            throw new InvalidInputException(
                    "Username already exists!");
        }

        String hash = PasswordUtil.hashPassword(password);

        Librarian librarian = new Librarian(
                0, name, phone, username, hash, true);

        return userDao.addUser(librarian);
    }

    public int addAdmin(
            User admin,
            String name,
            String phone,
            String username,
            String password) throws SQLException, InvalidInputException {

        checkAdmin(admin);

        validateNewUser(name, phone, username, password);

        if (userDao.findByUsername(username) != null) {
            throw new InvalidInputException(
                    "Username already exists!");
        }

        String hash = PasswordUtil.hashPassword(password);

        Admin newAdmin = new Admin(
                0, name, phone, username, hash, true);

        return userDao.addUser(newAdmin);
    }

    private void validateNewUser(
            String name,
            String phone,
            String username,
            String password) throws InvalidInputException {

        if (name == null || name.isBlank()
                || phone == null || phone.isBlank()
                || username == null || username.isBlank()
                || password == null || password.length() < 8) {

            throw new InvalidInputException(
                    "All fields are required. Password must contain at least 8 characters.");
        }
    }

    public List<User> getAllUsers(User admin)
            throws SQLException, InvalidInputException {

        checkAdmin(admin);

        return userDao.getAllUsers();
    }

    public List<User> searchUsers(User admin, String name)
            throws SQLException, InvalidInputException {

        checkAdmin(admin);

        if (name == null || name.isBlank()) {
            throw new InvalidInputException(
                    "Search name cannot be empty!");
        }

        return userDao.searchUsers(name);
    }

    private User getUser(int userId)
            throws SQLException, UserNotFoundException {

        User user = userDao.findById(userId);

        if (user == null) {
            throw new UserNotFoundException("User not found!");
        }

        return user;
    }

    public boolean deactivateUser(User admin, int userId)
            throws SQLException, UserNotFoundException,
            InvalidInputException {

        checkAdmin(admin);

        if (admin.getId() == userId) {
            throw new InvalidInputException(
                    "You cannot deactivate your own account!");
        }

        User user = getUser(userId);

        if (user instanceof Customer) {

            if (!loanDao.getActiveLoansByUser(userId).isEmpty()) {
                throw new InvalidInputException(
                        "Cannot deactivate a customer with active loans!");
            }
        }

        return userDao.updateActiveStatus(userId, false);
    }

    public boolean activateUser(User admin, int userId)
            throws SQLException, UserNotFoundException,
            InvalidInputException {

        checkAdmin(admin);

        getUser(userId);

        return userDao.updateActiveStatus(userId, true);
    }

    public boolean resetPassword(
            User admin,
            int userId,
            String newPassword) throws SQLException, UserNotFoundException,
            InvalidInputException {

        checkAdmin(admin);

        getUser(userId);

        if (newPassword == null || newPassword.length() < 8) {
            throw new InvalidInputException(
                    "Password must contain at least 8 characters!");
        }

        String hash = PasswordUtil.hashPassword(newPassword);

        return userDao.updatePassword(userId, hash);
    }

    public boolean updateLoanDays(
            User admin,
            String type,
            int loanDays) throws SQLException, InvalidInputException {

        checkAdmin(admin);

        if (loanDays <= 0) {
            throw new InvalidInputException(
                    "Loan days must be greater than zero!");
        }

        ItemType itemType = itemTypeDao.findByType(type);

        if (itemType == null) {
            throw new InvalidInputException(
                    "Invalid item type!");
        }

        return itemTypeDao.updateLoanDays(type, loanDays);
    }

    public boolean updateFinePerDay(
            User admin,
            String type,
            BigDecimal fine) throws SQLException, InvalidInputException {

        checkAdmin(admin);

        if (fine == null || fine.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidInputException(
                    "Fine cannot be negative!");
        }

        ItemType itemType = itemTypeDao.findByType(type);

        if (itemType == null) {
            throw new InvalidInputException(
                    "Invalid item type!");
        }

        return itemTypeDao.updateFinePerDay(type, fine);
    }
}
