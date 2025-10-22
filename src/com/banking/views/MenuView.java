package com.banking.views;

import com.banking.model.*;

public class MenuView {

    public static void displayWelcome() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        🏦 BANKING SYSTEM 🏦         ║");
        System.out.println("║      Botswana Banking Corporation    ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    public static void displayMainMenu() {
        System.out.println("\n════════════ MAIN MENU ════════════");
        System.out.println("1. 👤 Customer Login");
        System.out.println("2. 📊 View All Customers");
        System.out.println("3. 🏦 Bank Summary");
        System.out.println("4. ❌ Exit");
        System.out.println("═══════════════════════════════════");
        System.out.print("Choose an option (1-4): ");
    }

    public static void displayCustomerMenu(Customer customer) {
        System.out.println("\n══════════ CUSTOMER MENU ══════════");
        System.out.println("Welcome, " + customer.getFirstName() + " " + customer.getSurname());
        System.out.println("═══════════════════════════════════");
        System.out.println("1. 📋 View My Accounts");
        System.out.println("2. 💰 Deposit Funds");
        System.out.println("3. 🏧 Withdraw Funds");
        System.out.println("4. 🆕 Open New Account");
        System.out.println("5. 📈 Process Interest");
        System.out.println("6. ↩️  Logout");
        System.out.println("═══════════════════════════════════");
        System.out.print("Choose an option (1-6): ");
    }

    public static void displayAccountTypes() {
        System.out.println("\n════════ ACCOUNT TYPES ════════");
        System.out.println("1. 💰 Savings Account");
        System.out.println("   - Earns 0.05% monthly interest");
        System.out.println("   - No withdrawals allowed");
        System.out.println("2. 📈 Investment Account");
        System.out.println("   - Earns 5% monthly interest");
        System.out.println("   - Minimum BWP 500 to open");
        System.out.println("   - Withdrawals allowed");
        System.out.println("3. 💳 Cheque Account");
        System.out.println("   - For working customers only");
        System.out.println("   - No interest");
        System.out.println("   - Withdrawals allowed");
        System.out.println("═══════════════════════════════════");
    }
}