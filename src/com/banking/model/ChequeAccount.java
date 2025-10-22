package com.banking.model;

public class ChequeAccount implements Account {
    private String accountNumber;
    private double balance;
    private WorkingCustomer customer;

    public ChequeAccount(String accountNumber, double initialBalance, WorkingCustomer customer) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.customer = customer;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: BWP " + amount + " to Cheque Account");
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: BWP " + amount + " from Cheque Account");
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
}