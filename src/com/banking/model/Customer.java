package com.banking.model;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerId;
    private String firstName;
    private String surname;
    private List<Account> accounts;

    public Customer(String customerId, String firstName, String surname) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.surname = surname;
        this.accounts = new ArrayList<>();
    }

    // Add account to customer
    public void addAccount(Account account) {
        if (account != null && !accounts.contains(account)) {
            accounts.add(account);
        }
    }

    // Get all accounts for this customer
    public List<Account> getAccounts() {
        return accounts;
    }

    // Getters
    public String getCustomerId() { return customerId; }
    public String getFirstName() { return firstName; }
    public String getSurname() { return surname; }

    @Override
    public String toString() {
        return firstName + " " + surname + " (ID: " + customerId + ")";
    }
}