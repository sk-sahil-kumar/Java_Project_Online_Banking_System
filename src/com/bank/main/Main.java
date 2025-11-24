package com.bank.main;

import com.bank.model.User;
import com.bank.service.BankingService;
import com.bank.service.UserService;

import java.util.Scanner;

public class Main {
    private static UserService userService = new UserService();
    private static BankingService bankingService = new BankingService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Online Banking System (Console Demo) ---");
        while (true) {
            System.out.println("1. Register\n2. Login\n3. Exit");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());
            if (ch == 1) registerFlow();
            else if (ch == 2) loginFlow();
            else break;
        }
        System.out.println("Goodbye");
    }

    private static void registerFlow() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();
        User u = new User(name, email, pass, 0);
        boolean ok = userService.register(u);
        System.out.println(ok ? "Registered. ID=" + u.getId() : "Registration failed");
    }

    private static void loginFlow() {
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();
        User u = userService.login(email, pass);
        if (u == null) { System.out.println("Login failed"); return; }
        System.out.println("Welcome, " + u.getName() + ", Balance=" + u.getBalance());
        userMenu(u);
    }

    private static void userMenu(User u) {
        while (true) {
            System.out.println("1.Deposit 2.Withdraw 3.Transfer 4.Exit");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());
            if (ch == 1) {
                System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine());
                if (bankingService.deposit(u, amt)) System.out.println("Deposited. New balance=" + u.getBalance());
                else System.out.println("Deposit failed");
            } else if (ch == 2) {
                System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine());
                if (bankingService.withdraw(u, amt)) System.out.println("Withdrawn. New balance=" + u.getBalance());
                else System.out.println("Withdraw failed");
            } else if (ch == 3) {
                System.out.print("Receiver email: "); String email = sc.nextLine();
                User recv = userService.findByEmail(email);
                if (recv == null) { System.out.println("Receiver not found"); continue; }
                System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine());
                if (bankingService.transfer(u, recv, amt)) System.out.println("Transferred. Your balance=" + u.getBalance());
                else System.out.println("Transfer failed");
            } else break;
        }
    }
}
