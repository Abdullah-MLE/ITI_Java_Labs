package com.library;

import com.library.dao.UserDao;
import com.library.model.Admin;
import com.library.model.Librarian;
import com.library.model.Customer;
import com.library.util.PasswordUtil;

import java.sql.SQLException;

public class SeedUsers {

    public static void main(String[] args) throws SQLException {

        UserDao userDao = new UserDao();

        createUser(userDao,
                new Admin(0, "Sara Admin", "01011111111",
                        "sara_admin",
                        PasswordUtil.hashPassword("Admin123"), true));

        createUser(userDao,
                new Librarian(0, "Omar Librarian", "01022222222",
                        "omar_lib",
                        PasswordUtil.hashPassword("Librarian123"), true));

        createUser(userDao,
                new Customer(0, "Ali Customer", "01033333333",
                        "ali_customer",
                        PasswordUtil.hashPassword("Customer123"), true));

        createUser(userDao,
                new Customer(0, "Mona Customer", "01044444444",
                        "mona_customer",
                        PasswordUtil.hashPassword("Customer123"), true));

        System.out.println("Test users created successfully!");
    }

    private static void createUser(UserDao userDao, com.library.model.User user)
            throws SQLException {

        if (userDao.findByUsername(user.getUsername()) == null) {
            int id = userDao.addUser(user);
            System.out.println(
                    user.getUsername() + " created. ID: " + id
            );
        } else {
            System.out.println(
                    user.getUsername() + " already exists. Skipped."
            );
        }
    }
}