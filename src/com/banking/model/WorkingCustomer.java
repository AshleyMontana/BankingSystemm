package com.banking.model;

public class WorkingCustomer extends Customer {
    private String companyName;
    private String companyAddress;

    public WorkingCustomer(String customerId, String firstName, String surname,
                           String companyName, String companyAddress) {
        super(customerId, firstName, surname);
        this.companyName = companyName;
        this.companyAddress = companyAddress;
    }

    // Getters
    public String getCompanyName() { return companyName; }
    public String getCompanyAddress() { return companyAddress; }

    @Override
    public String toString() {
        return getFirstName() + " " + getSurname() + " (ID: " + getCustomerId() +
                ") - Works at: " + companyName;
    }
}