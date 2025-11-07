package com.smartbank.entity;

public class CurrentAccount extends Account{
    private final double interestRate = 0.02;
    public CurrentAccount(int accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * (interestRate / 12);
    }

}
