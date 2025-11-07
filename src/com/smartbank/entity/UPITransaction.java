package com.smartbank.entity;

import com.smartbank.interfaces.TransactionProcessor;

public class UPITransaction implements TransactionProcessor {
    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            System.out.println("UPITransaction processed: ₹" + amount);
        } else {
            System.out.println("Invalid UPI amount");
        }

    }

    @Override
    public boolean refund(double amount) {

        if (TransactionProcessor.validate(amount)) {
            System.out.println("UPITransaction refund: ₹" + amount);
            return true;
        }
        System.out.println("UPITransaction refund failed");
        return false;
    }
    }

