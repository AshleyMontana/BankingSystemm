package com.banking.model;

public class InvestmentAccount implements Account {
    private String accountNumber;
    private double balance;
    private Customer customer;
    private static final double MINIMUM_BALANCE = 500.00;

    public InvestmentAccount(String accountNumber, double initialBalance, Customer customer) {
        if (initialBalance < MINIMUM_BALANCE) {
            throw new IllegalArgumentException("Investment account needs at least BWP " + MINIMUM_BALANCE + " to open!");
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.customer = customer;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: BWP " + amount + " to Investment Account");
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: BWP " + amount + " from Investment Account");
            return true;
        } else {
            System.out.println("ERROR: Cannot withdraw BWP " + amount + ". Available: BWP " + balance);
            return false;
        }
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
        double interest = balance * 0.05; // 5% interest
        balance += interest;
        System.out.println("5% Interest added: BWP " + interest);
    }
}