package com.smartbank.enums;

public enum AccountType {
    SAVINGS(4),CURRENT(3),LOAN(10);

    private final int  interestRate;
    AccountType(int interestRate) {
        this.interestRate = interestRate;
    }

    public int getInterestRate(){
        return interestRate;
    }
}
