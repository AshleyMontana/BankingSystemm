package com.banking;

import com.banking.model.*;
import com.banking.views.MenuView;
import com.banking.views.CustomerView;

import java.util.Scanner;

public class Main {
    private static Bank bank;
    private static Scanner scanner;
    private static Customer currentCustomer;

    public static void main(String[] args) {
        initializeBank();
        scanner = new Scanner(System.in);
        runApplication();
    }

    private static void initializeBank() {
        bank = new Bank("Botswana Banking Corporation");

        // Create test customers
        Customer john = new Customer("C001", "John", "Doe");
        WorkingCustomer jane = new WorkingCustomer("C002", "Jane", "Smith",
                "Tech Corp", "Gaborone");

        bank.addCustomer(john);
        bank.addCustomer(jane);

        // Create test accounts
        bank.addAccount(new SavingsAccount("SAV001", 1500.00, john));
        bank.addAccount(new InvestmentAccount("INV001", 800.00, john));
        bank.addAccount(new ChequeAccount("CHQ001", 3000.00, jane));
        bank.addAccount(new SavingsAccount("SAV002", 500.00, jane));
    }

    private static void runApplication() {
        MenuView.displayWelcome();

        while (true) {
            if (currentCustomer == null) {
                showMainMenu();
            } else {
                showCustomerMenu();
            }
        }
    }

    private static void showMainMenu() {
        MenuView.displayMainMenu();
        int choice = getIntInput();

        switch (choice) {
            case 1:
                customerLogin();
                break;
            case 2:
                CustomerView.displayAllCustomers(bank);
                break;
            case 3:
                CustomerView.displayBankSummary(bank);
                break;
            case 4:
                System.out.println("\nThank you for using Botswana Banking System! 👋");
                System.exit(0);
                break;
            default:
                System.out.println("❌ Invalid choice. Please try again.");
        }
    }

    private static void showCustomerMenu() {
        MenuView.displayCustomerMenu(currentCustomer);
        int choice = getIntInput();

        switch (choice) {
            case 1:
                CustomerView.displayCustomerAccounts(currentCustomer);
                break;
            case 2:
                depositFunds();
                break;
            case 3:
                withdrawFunds();
                break;
            case 4:
                openNewAccount();
                break;
            case 5:
                processInterest();
                break;
            case 6:
                System.out.println("👋 Goodbye, " + currentCustomer.getFirstName() + "!");
                currentCustomer = null;
                break;
            default:
                System.out.println("❌ Invalid choice. Please try again.");
        }
    }

    private static void customerLogin() {
        System.out.print("\nEnter Customer ID: ");
        String customerId = scanner.nextLine().trim();

        Customer customer = bank.findCustomer(customerId);
        if (customer != null) {
            currentCustomer = customer;
            System.out.println("✅ Login successful! Welcome " + customer.getFirstName() + "!");
        } else {
            System.out.println("❌ Customer not found. Try C001 or C002");
        }
    }

    private static void depositFunds() {
        CustomerView.displayCustomerAccounts(currentCustomer);
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();

        Account account = findCustomerAccount(accountNumber);
        if (account == null) {
            System.out.println("❌ Account not found.");
            return;
        }

        System.out.print("Enter amount to deposit: BWP ");
        double amount = getDoubleInput();

        if (amount > 0) {
            account.deposit(amount);
            System.out.println("✅ Deposit successful!");
        } else {
            System.out.println("❌ Amount must be positive.");
        }
    }

    private static void withdrawFunds() {
        CustomerView.displayCustomerAccounts(currentCustomer);
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();

        Account account = findCustomerAccount(accountNumber);
        if (account == null) {
            System.out.println("❌ Account not found.");
            return;
        }

        if (account instanceof SavingsAccount) {
            System.out.println("❌ Cannot withdraw from Savings Account.");
            return;
        }

        System.out.print("Enter amount to withdraw: BWP ");
        double amount = getDoubleInput();

        if (amount > 0) {
            boolean success = account.withdraw(amount);
            if (success) {
                System.out.println("✅ Withdrawal successful!");
            } else {
                System.out.println("❌ Withdrawal failed. Check your balance.");
            }
        } else {
            System.out.println("❌ Amount must be positive.");
        }
    }

    private static void openNewAccount() {
        MenuView.displayAccountTypes();
        System.out.print("Choose account type (1-3): ");
        int typeChoice = getIntInput();

        System.out.print("Enter new account number: ");
        String accountNumber = scanner.nextLine().trim();

        System.out.print("Enter initial deposit: BWP ");
        double initialDeposit = getDoubleInput();

        boolean success = false;
        switch (typeChoice) {
            case 1:
                SavingsAccount savings = new SavingsAccount(accountNumber, initialDeposit, currentCustomer);
                bank.addAccount(savings);
                success = true;
                break;
            case 2:
                try {
                    InvestmentAccount investment = new InvestmentAccount(accountNumber, initialDeposit, currentCustomer);
                    bank.addAccount(investment);
                    success = true;
                } catch (IllegalArgumentException e) {
                    System.out.println("❌ " + e.getMessage());
                }
                break;
            case 3:
                if (currentCustomer instanceof WorkingCustomer) {
                    ChequeAccount cheque = new ChequeAccount(accountNumber, initialDeposit, (WorkingCustomer) currentCustomer);
                    bank.addAccount(cheque);
                    success = true;
                } else {
                    System.out.println("❌ Cheque accounts are only for working customers.");
                }
                break;
            default:
                System.out.println("❌ Invalid account type.");
        }

        if (success) {
            System.out.println("✅ Account opened successfully!");
        }
    }

    private static void processInterest() {
        System.out.println("\n💰 Processing monthly interest...");
        for (Account account : currentCustomer.getAccounts()) {
            if (account instanceof SavingsAccount) {
                ((SavingsAccount) account).addInterest();
            } else if (account instanceof InvestmentAccount) {
                ((InvestmentAccount) account).addInterest();
            }
        }
        System.out.println("✅ Interest processed for all accounts!");
    }

    private static Account findCustomerAccount(String accountNumber) {
        for (Account account : currentCustomer.getAccounts()) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Please enter a valid number: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Please enter a valid amount: ");
            }
        }
    }
}