package com.banking.views;

import com.banking.model.*;

public class CustomerView {

    public static void displayCustomerAccounts(Customer customer) {
        System.out.println("\n════════ YOUR ACCOUNTS ════════");
        System.out.println("Customer: " + customer.getFirstName() + " " + customer.getSurname());
        System.out.println("ID: " + customer.getCustomerId());
        System.out.println("═══════════════════════════════════");

        if (customer.getAccounts().isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for (Account account : customer.getAccounts()) {
                String accountType = getAccountType(account);
                String icon = getAccountIcon(account);
                System.out.println(icon + " " + account.getAccountNumber() + " - " + accountType);
                System.out.println("   Balance: BWP " + String.format("%.2f", account.getBalance()));
                System.out.println("   ──────────────────────────");
            }
        }
    }

    public static void displayBankSummary(Bank bank) {
        System.out.println("\n════════ BANK SUMMARY ════════");
        System.out.println("Bank: " + bank.getName());
        System.out.println("Total Customers: " + bank.getCustomers().size());
        System.out.println("Total Accounts: " + bank.getAccounts().size());

        double totalBalance = 0;
        for (Account account : bank.getAccounts()) {
            totalBalance += account.getBalance();
        }
        System.out.println("Total Balance: BWP " + String.format("%.2f", totalBalance));
        System.out.println("═══════════════════════════════════");
    }

    public static void displayAllCustomers(Bank bank) {
        System.out.println("\n════════ ALL CUSTOMERS ════════");
        for (Customer customer : bank.getCustomers()) {
            System.out.println("👤 " + customer.getFirstName() + " " + customer.getSurname());
            System.out.println("   ID: " + customer.getCustomerId());
            System.out.println("   Accounts: " + customer.getAccounts().size());
            if (customer instanceof WorkingCustomer) {
                WorkingCustomer wc = (WorkingCustomer) customer;
                System.out.println("   Company: " + wc.getCompanyName());
            }
            System.out.println("   ──────────────────────────");
        }
    }

    private static String getAccountType(Account account) {
        if (account instanceof SavingsAccount) return "Savings Account";
        if (account instanceof InvestmentAccount) return "Investment Account";
        if (account instanceof ChequeAccount) return "Cheque Account";
        return "Unknown Account";
    }

    private static String getAccountIcon(Account account) {
        if (account instanceof SavingsAccount) return "💰";
        if (account instanceof InvestmentAccount) return "📈";
        if (account instanceof ChequeAccount) return "💳";
        return "❓";
    }
}