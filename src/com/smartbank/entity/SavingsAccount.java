package com.smartbank.entity;

public class SavingsAccount extends Account{
    private final double interestRate = 0.02;
    public SavingsAccount(int accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }
    @Override
    public double calculateMonthlyInterest() {
        return balance * (interestRate / 12);
    }


    public void applyCashback(String type) {
        if (type.equalsIgnoreCase("standard")) {
            balance += 50;
            System.out.println("Standard cashback of ₹50 applied.");
        } else {
            System.out.println("Incorrect type");
        }
    }

    public void applyCashback(String type, double percent) {
        if (type.equalsIgnoreCase("premium")) {
            double cashback = balance * percent / 100;
            balance += cashback;
            System.out.println("Premium cashback of ₹" + cashback + " applied.");
        } else {
            System.out.println("Incorrect type");
        }
    }
}
