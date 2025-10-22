package com.banking.model;

public interface Account {
    void deposit(double amount);
    boolean withdraw(double amount);
    double getBalance();
    String getAccountNumber();
    Customer getCustomer();  // Added this method
}