package services;

import dao.UserDao;
import model.users.User;

public class AuthService {
    private final UserDao userDao;

    public AuthService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User authenticateUser(String username, String password) {
        User user = userDao.getUserByUsername(username);
        if (user != null
                && DataValidation.isMatchingPassword(password, user.getPasswordHash())) {
            return user;
        }
        return null;
    }
}