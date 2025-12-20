package com.bank.service;

import com.bank.dao.UserDAO;
import com.bank.model.User;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    public boolean register(User u) {
        return userDAO.register(u);
    }

    public User login(String email, String password) {
        return userDAO.login(email, password);
    }

    public User findByEmail(String email) {
        return userDAO.findByEmail(email);
    }
}
