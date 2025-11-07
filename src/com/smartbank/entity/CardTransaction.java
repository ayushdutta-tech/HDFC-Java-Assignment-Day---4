package com.smartbank.entity;

import com.smartbank.interfaces.TransactionProcessor;
public class CardTransaction implements TransactionProcessor {
public void process(double amount) {
    if (TransactionProcessor.validate(amount)) {
        System.out.println("CardTransaction processed: ₹" + amount);
    } else {
        System.out.println("Invalid card amount");
    }
}

@Override
public boolean refund(double amount) {
    if (TransactionProcessor.validate(amount)) {
        System.out.println("CardTransaction refund: ₹" + amount);
        return true;
    }
    System.out.println("CardTransaction refund failed");
    return false;
}
}
