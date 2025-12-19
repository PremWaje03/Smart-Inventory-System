package dao;

import models.User;


public interface UserDAO {
    User login(String username, String password);
    void addUser(User user);
}
