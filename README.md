# Online Banking System (Java + JDBC)

## Overview
Simple console-based Online Banking System demonstrating Core Java, OOP, JDBC and MySQL.

## How to setup
1. Install MySQL and create database using `database.sql`
2. Update DB credentials in `com.bank.db.DBConnection`
3. Add MySQL Connector/J to project classpath (pom.xml or jar)
4. Compile and run `com.bank.main.Main`

## Project structure
See src/com/... folders for classes.

## Features
- Register, Login
- Deposit, Withdraw, Transfer
- Transaction history saved to DB (transactions table)

## Notes
- Passwords are stored in plain text for simplicity (DO NOT use in production). Consider hashing.
