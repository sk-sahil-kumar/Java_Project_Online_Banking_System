package com.bank.main;

import com.bank.model.User;
import com.bank.service.BankingService;
import com.bank.service.UserService;

import java.util.Scanner;

/**
 * Console version of the Banking Application (No JavaFX required)
 * Use this if you don't want to install JavaFX
 */
public class MainConsole {
    private static UserService userService = new UserService();
    private static BankingService bankingService = new BankingService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Online Banking System (Console)");
        System.out.println("========================================");
        System.out.println();
        
        while (true) {
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            
            try {
                int ch = Integer.parseInt(sc.nextLine().trim());
                
                if (ch == 1) {
                    registerFlow();
                } else if (ch == 2) {
                    loginFlow();
                } else if (ch == 3) {
                    break;
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
            System.out.println();
        }
        
        System.out.println("Thank you for using Online Banking System!");
        sc.close();
    }

    private static void registerFlow() {
        System.out.println("\n--- Registration ---");
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        
        System.out.print("Password: ");
        String pass = sc.nextLine();
        
        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            System.out.println("Error: All fields are required!");
            return;
        }
        
        User u = new User(name, email, pass, 0);
        boolean ok = userService.register(u);
        
        if (ok) {
            System.out.println("✓ Registration successful! Your ID: " + u.getId());
        } else {
            System.out.println("✗ Registration failed. Email may already exist.");
        }
    }

    private static void loginFlow() {
        System.out.println("\n--- Login ---");
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        
        System.out.print("Password: ");
        String pass = sc.nextLine();
        
        User u = userService.login(email, pass);
        
        if (u == null) {
            System.out.println("✗ Login failed. Invalid email or password.");
            return;
        }
        
        System.out.println("\n✓ Welcome, " + u.getName() + "!");
        System.out.println("  Balance: $" + String.format("%.2f", u.getBalance()));
        userMenu(u);
    }

    private static void userMenu(User u) {
        while (true) {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. View Balance");
            System.out.println("5. Logout");
            System.out.print("Choose: ");
            
            try {
                int ch = Integer.parseInt(sc.nextLine().trim());
                
                if (ch == 1) {
                    deposit(u);
                } else if (ch == 2) {
                    withdraw(u);
                } else if (ch == 3) {
                    transfer(u);
                } else if (ch == 4) {
                    System.out.println("\nCurrent Balance: $" + String.format("%.2f", u.getBalance()));
                } else if (ch == 5) {
                    break;
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void deposit(User u) {
        System.out.print("\nEnter amount to deposit: $");
        try {
            double amt = Double.parseDouble(sc.nextLine().trim());
            if (bankingService.deposit(u, amt)) {
                System.out.println("✓ Deposit successful!");
                System.out.println("  New balance: $" + String.format("%.2f", u.getBalance()));
            } else {
                System.out.println("✗ Deposit failed. Amount must be greater than 0.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid amount. Please enter a number.");
        }
    }

    private static void withdraw(User u) {
        System.out.print("\nEnter amount to withdraw: $");
        try {
            double amt = Double.parseDouble(sc.nextLine().trim());
            if (bankingService.withdraw(u, amt)) {
                System.out.println("✓ Withdrawal successful!");
                System.out.println("  New balance: $" + String.format("%.2f", u.getBalance()));
            } else {
                System.out.println("✗ Withdrawal failed. Insufficient balance or invalid amount.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid amount. Please enter a number.");
        }
    }

    private static void transfer(User u) {
        System.out.print("\nEnter receiver email: ");
        String email = sc.nextLine().trim();
        
        User receiver = userService.findByEmail(email);
        if (receiver == null) {
            System.out.println("✗ Receiver not found.");
            return;
        }
        
        System.out.print("Enter amount to transfer: $");
        try {
            double amt = Double.parseDouble(sc.nextLine().trim());
            if (bankingService.transfer(u, receiver, amt)) {
                System.out.println("✓ Transfer successful!");
                System.out.println("  Your new balance: $" + String.format("%.2f", u.getBalance()));
                System.out.println("  Transferred to: " + receiver.getName());
            } else {
                System.out.println("✗ Transfer failed. Insufficient balance or invalid amount.");
            }
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid amount. Please enter a number.");
        }
    }
}

