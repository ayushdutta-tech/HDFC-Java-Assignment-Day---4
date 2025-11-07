package com.smartbank.interfaces;

public interface TransactionProcessor {

    void process(double amount);

    boolean refund(double amount);

    default void printReceipt(){
        System.out.println("Transaction Complete");
    }

    static boolean validate(double amount){
        return amount>0;
    }
}
