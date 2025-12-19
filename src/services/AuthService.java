package services;

import dao.UserDAO;
import dao.UserDAOImpl;
import models.User;

public class AuthService {

    private UserDAO userDAO = new UserDAOImpl();

    public User login(String username, String password) {
        return userDAO.login(username, password);
    }
}
