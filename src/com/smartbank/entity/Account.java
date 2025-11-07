package com.smartbank.entity;

public abstract class Account {

    private int accountNumber;
    private String customerName;
    protected double balance;
    final String BANK_NAME = "SmartBank";
    final String IFSC_CODE = "SMRT0001234";



    public Account(int accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public abstract double calculateMonthlyInterest();

    public void printAccountDetails() {
        System.out.println("Bank Name: " + BANK_NAME);
        System.out.println("IFSC Code: " + IFSC_CODE);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: ₹" + balance);
    }

    @Override
    public String toString() {
        return accountNumber + " - " + customerName + " - ₹" + balance;
    }

}
