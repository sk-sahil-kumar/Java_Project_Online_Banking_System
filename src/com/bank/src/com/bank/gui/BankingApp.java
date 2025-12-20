package com.bank.gui;

import com.bank.model.User;
import com.bank.service.BankingService;
import com.bank.service.UserService;
import com.bank.util.InputValidator;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BankingApp extends Application {
    private UserService userService = new UserService();
    private BankingService bankingService = new BankingService();
    private User currentUser = null;
    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Online Banking System");
        showLoginScreen();
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void showLoginScreen() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Online Banking System");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setPrefWidth(250);
        emailField.setStyle("-fx-font-size: 14px;");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setPrefWidth(250);
        passwordField.setStyle("-fx-font-size: 14px;");

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(250);
        loginButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        loginButton.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password = passwordField.getText();
            if (email.isEmpty() || password.isEmpty()) {
                showAlert("Error", "Please enter both email and password", Alert.AlertType.ERROR);
                return;
            }
            if (!InputValidator.isValidEmail(email)) {
                showAlert("Error", "Invalid email format", Alert.AlertType.ERROR);
                return;
            }
            User user = userService.login(email, password);
            if (user != null) {
                currentUser = user;
                showMainMenu();
            } else {
                showAlert("Login Failed", "Invalid email or password", Alert.AlertType.ERROR);
            }
        });

        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(250);
        registerButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        registerButton.setOnAction(e -> showRegisterScreen());

        root.getChildren().addAll(titleLabel, emailField, passwordField, loginButton, registerButton);

        Scene scene = new Scene(root, 400, 350);
        primaryStage.setScene(scene);
    }

    private void showRegisterScreen() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Register New Account");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");
        nameField.setPrefWidth(250);
        nameField.setStyle("-fx-font-size: 14px;");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setPrefWidth(250);
        emailField.setStyle("-fx-font-size: 14px;");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setPrefWidth(250);
        passwordField.setStyle("-fx-font-size: 14px;");

        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(250);
        registerButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        registerButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = passwordField.getText();
            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                showAlert("Error", "Please fill all fields", Alert.AlertType.ERROR);
                return;
            }
            if (!InputValidator.isValidEmail(email)) {
                showAlert("Error", "Invalid email format", Alert.AlertType.ERROR);
                return;
            }
            if (password.length() < 6) {
                showAlert("Error", "Password must be at least 6 characters", Alert.AlertType.ERROR);
                return;
            }
            User user = new User(name, email, password, 0);
            if (userService.register(user)) {
                showAlert("Success", "Registration successful! Please login.", Alert.AlertType.INFORMATION);
                showLoginScreen();
            } else {
                showAlert("Error", "Registration failed. Email may already exist.", Alert.AlertType.ERROR);
            }
        });

        Button backButton = new Button("Back to Login");
        backButton.setPrefWidth(250);
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px;");
        backButton.setOnAction(e -> showLoginScreen());

        root.getChildren().addAll(titleLabel, nameField, emailField, passwordField, registerButton, backButton);

        Scene scene = new Scene(root, 400, 450);
        primaryStage.setScene(scene);
    }

    private void showMainMenu() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label welcomeLabel = new Label("Welcome, " + currentUser.getName() + "!");
        welcomeLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label balanceLabel = new Label("Balance: $" + String.format("%.2f", currentUser.getBalance()));
        balanceLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #27ae60; -fx-font-weight: bold;");

        Button depositButton = new Button("Deposit");
        depositButton.setPrefWidth(200);
        depositButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        depositButton.setOnAction(e -> showDepositScreen());

        Button withdrawButton = new Button("Withdraw");
        withdrawButton.setPrefWidth(200);
        withdrawButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        withdrawButton.setOnAction(e -> showWithdrawScreen());

        Button transferButton = new Button("Transfer");
        transferButton.setPrefWidth(200);
        transferButton.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        transferButton.setOnAction(e -> showTransferScreen());

        Button logoutButton = new Button("Logout");
        logoutButton.setPrefWidth(200);
        logoutButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px;");
        logoutButton.setOnAction(e -> {
            currentUser = null;
            showLoginScreen();
        });

        root.getChildren().addAll(welcomeLabel, balanceLabel, depositButton, withdrawButton, transferButton, logoutButton);

        Scene scene = new Scene(root, 400, 400);
        primaryStage.setScene(scene);
    }

    private void showDepositScreen() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Deposit Money");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField amountField = new TextField();
        amountField.setPromptText("Amount");
        amountField.setPrefWidth(250);
        amountField.setStyle("-fx-font-size: 14px;");

        Button depositButton = new Button("Deposit");
        depositButton.setPrefWidth(250);
        depositButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        depositButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                if (!InputValidator.isValidAmount(amount)) {
                    showAlert("Error", "Amount must be greater than 0", Alert.AlertType.ERROR);
                    return;
                }
                if (bankingService.deposit(currentUser, amount)) {
                    showAlert("Success", "Deposit successful! New balance: $" + String.format("%.2f", currentUser.getBalance()), Alert.AlertType.INFORMATION);
                    showMainMenu();
                } else {
                    showAlert("Error", "Deposit failed", Alert.AlertType.ERROR);
                }
            } catch (NumberFormatException ex) {
                showAlert("Error", "Please enter a valid amount", Alert.AlertType.ERROR);
            }
        });

        Button backButton = new Button("Back");
        backButton.setPrefWidth(250);
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px;");
        backButton.setOnAction(e -> showMainMenu());

        root.getChildren().addAll(titleLabel, amountField, depositButton, backButton);

        Scene scene = new Scene(root, 400, 300);
        primaryStage.setScene(scene);
    }

    private void showWithdrawScreen() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Withdraw Money");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label balanceLabel = new Label("Available Balance: $" + String.format("%.2f", currentUser.getBalance()));
        balanceLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #27ae60;");

        TextField amountField = new TextField();
        amountField.setPromptText("Amount");
        amountField.setPrefWidth(250);
        amountField.setStyle("-fx-font-size: 14px;");

        Button withdrawButton = new Button("Withdraw");
        withdrawButton.setPrefWidth(250);
        withdrawButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        withdrawButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                if (!InputValidator.isValidAmount(amount)) {
                    showAlert("Error", "Amount must be greater than 0", Alert.AlertType.ERROR);
                    return;
                }
                if (bankingService.withdraw(currentUser, amount)) {
                    showAlert("Success", "Withdrawal successful! New balance: $" + String.format("%.2f", currentUser.getBalance()), Alert.AlertType.INFORMATION);
                    showMainMenu();
                } else {
                    showAlert("Error", "Withdrawal failed. Insufficient balance or invalid amount.", Alert.AlertType.ERROR);
                }
            } catch (NumberFormatException ex) {
                showAlert("Error", "Please enter a valid amount", Alert.AlertType.ERROR);
            }
        });

        Button backButton = new Button("Back");
        backButton.setPrefWidth(250);
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px;");
        backButton.setOnAction(e -> showMainMenu());

        root.getChildren().addAll(titleLabel, balanceLabel, amountField, withdrawButton, backButton);

        Scene scene = new Scene(root, 400, 300);
        primaryStage.setScene(scene);
    }

    private void showTransferScreen() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");

        Label titleLabel = new Label("Transfer Money");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label balanceLabel = new Label("Your Balance: $" + String.format("%.2f", currentUser.getBalance()));
        balanceLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #27ae60;");

        TextField emailField = new TextField();
        emailField.setPromptText("Receiver Email");
        emailField.setPrefWidth(250);
        emailField.setStyle("-fx-font-size: 14px;");

        TextField amountField = new TextField();
        amountField.setPromptText("Amount");
        amountField.setPrefWidth(250);
        amountField.setStyle("-fx-font-size: 14px;");

        Button transferButton = new Button("Transfer");
        transferButton.setPrefWidth(250);
        transferButton.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        transferButton.setOnAction(e -> {
            try {
                String receiverEmail = emailField.getText().trim();
                double amount = Double.parseDouble(amountField.getText().trim());
                if (receiverEmail.isEmpty()) {
                    showAlert("Error", "Please enter receiver email", Alert.AlertType.ERROR);
                    return;
                }
                if (!InputValidator.isValidEmail(receiverEmail)) {
                    showAlert("Error", "Invalid email format", Alert.AlertType.ERROR);
                    return;
                }
                if (!InputValidator.isValidAmount(amount)) {
                    showAlert("Error", "Amount must be greater than 0", Alert.AlertType.ERROR);
                    return;
                }
                User receiver = userService.findByEmail(receiverEmail);
                if (receiver == null) {
                    showAlert("Error", "Receiver not found", Alert.AlertType.ERROR);
                    return;
                }
                if (bankingService.transfer(currentUser, receiver, amount)) {
                    showAlert("Success", "Transfer successful! Your new balance: $" + String.format("%.2f", currentUser.getBalance()), Alert.AlertType.INFORMATION);
                    showMainMenu();
                } else {
                    showAlert("Error", "Transfer failed. Insufficient balance or invalid amount.", Alert.AlertType.ERROR);
                }
            } catch (NumberFormatException ex) {
                showAlert("Error", "Please enter a valid amount", Alert.AlertType.ERROR);
            }
        });

        Button backButton = new Button("Back");
        backButton.setPrefWidth(250);
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-size: 14px;");
        backButton.setOnAction(e -> showMainMenu());

        root.getChildren().addAll(titleLabel, balanceLabel, emailField, amountField, transferButton, backButton);

        Scene scene = new Scene(root, 400, 350);
        primaryStage.setScene(scene);
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

