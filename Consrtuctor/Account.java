package com.constructor_1;

import java.util.Scanner;

public class Account {
	Scanner scanner = new Scanner(System.in);

    private long accountNumber;
    private double balance;

    public void setAccountNumber(long n) {
        accountNumber = n;
    }
    public long getAccountNumber() {
        return accountNumber;
    }
    public void setBalance(double b) {
        balance = b;
    }
    public double getBalance() {
        return balance;
    }
    // non-parameterized constructor
    public Account() {
        accept();
        validation();
    }
    // parameterized constructor
    public Account(long n, double b) {
        accountNumber = n;
        balance = b;
        validation();
    }
    // validation
    public void validation() {
        boolean valid = true;
        if (accountNumber <= 0) {
            System.out.println("Error: Account number must be positive.");
            valid = false;
        }
        if (balance < 0) {
            System.out.println("Error: Balance must be non-negative.");
            valid = false;
        }
        if (valid) 
            display();
    }
    //accept data method
    public void accept() {
        System.out.println("Account number: ");
        setAccountNumber(scanner.nextLong());

        System.out.println("Account balance: ");
        setBalance(scanner.nextDouble());
    }
    // display data method
    public void display() {
        System.out.println("Account number: " + getAccountNumber());
        System.out.println("Account balance: " + getBalance());
    }

}
