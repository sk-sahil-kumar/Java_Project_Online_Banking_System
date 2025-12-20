package com.bank.service;

import com.bank.dao.TransactionDAO;
import com.bank.dao.UserDAO;
import com.bank.model.User;

public class BankingService {
    private UserDAO userDAO = new UserDAO();
    private TransactionDAO tDAO = new TransactionDAO();

    public boolean deposit(User u, double amt) {
        if (amt <= 0) return false;
        double newBalance = u.getBalance() + amt;
        userDAO.updateBalance(u.getId(), newBalance);
        tDAO.addTransaction(u.getId(), "DEPOSIT", amt);
        u.setBalance(newBalance);
        return true;
    }

    public boolean withdraw(User u, double amt) {
        if (amt <= 0 || amt > u.getBalance()) return false;
        double newBalance = u.getBalance() - amt;
        userDAO.updateBalance(u.getId(), newBalance);
        tDAO.addTransaction(u.getId(), "WITHDRAW", amt);
        u.setBalance(newBalance);
        return true;
    }

    public boolean transfer(User sender, User receiver, double amt) {
        if (amt <= 0 || sender.getId() == receiver.getId()) return false;
        if (!withdraw(sender, amt)) return false;
        deposit(receiver, amt);
        tDAO.addTransaction(sender.getId(), "TRANSFER_OUT", amt);
        tDAO.addTransaction(receiver.getId(), "TRANSFER_IN", amt);
        return true;
    }
}
