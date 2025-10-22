package com.banking.model;

public class SavingsAccount implements Account {
    private String accountNumber;
    private double balance;
    private Customer customer;

    public SavingsAccount(String accountNumber, double initialBalance, Customer customer) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.customer = customer;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: BWP " + amount + " to Savings Account");
        }
    }

    @Override
    public boolean withdraw(double amount) {
        System.out.println("ERROR: Cannot withdraw from Savings Account!");
        return false;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public Customer getCustomer() {
        return customer;
    }

    public void addInterest() {
        double interest = balance * 0.0005; // 0.05%
        balance += interest;
        System.out.println("Interest added: BWP " + interest);
    }
}