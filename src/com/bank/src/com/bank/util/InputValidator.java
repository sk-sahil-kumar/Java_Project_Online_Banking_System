package com.bank.util;

public class InputValidator {

    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$") ;
    }

    public static boolean isValidAmount(double amt) {
        return amt > 0;
    }
}
