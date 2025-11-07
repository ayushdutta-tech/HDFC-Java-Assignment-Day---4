package com.smartbank.main;

import com.smartbank.entity.*;
import com.smartbank.enums.AccountType;
import com.smartbank.interfaces.InterestCalculator;
import com.smartbank.interfaces.TransactionProcessor;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Account savings = new SavingsAccount(866414, "Alice", 10000);
        Account current = new CurrentAccount(988687, "Bob", 20000);

        System.out.println("Savings Account details: ");
        savings.printAccountDetails();
        System.out.println("Monthly Interest: ₹" + savings.calculateMonthlyInterest());
        System.out.println(savings);

        System.out.println("Current Account details: ");
        current.printAccountDetails();
        System.out.println("Monthly Interest: ₹" + current.calculateMonthlyInterest());
        System.out.println(current);

        System.out.println("Cashback: ");
        ((SavingsAccount) savings).applyCashback("standard");
        ((SavingsAccount) savings).applyCashback("premium", 1.5);

        System.out.println("\nUpdated Balance in Savings: ₹" + savings.getBalance());

        List<TransactionProcessor> transactions = Arrays.asList(
                new UPITransaction(),
                new CardTransaction(),
                new UPITransaction(),
                new CardTransaction(),
                new UPITransaction()
        );

        System.out.println("Successful Refunds:");
        transactions.stream()
                .filter(tp -> tp.refund(100))
                .map(tp -> tp.getClass().getSimpleName())
                .distinct()
                .forEach(System.out::println);


        long upiCount = transactions.stream()
                .filter(tp -> tp instanceof UPITransaction)
                .count();
        System.out.println("UPITransaction count: " + upiCount);


        System.out.println("Sorted names:");
        transactions.stream()
                .map(tp -> tp.getClass().getSimpleName())
                .distinct()
                .sorted()
                .forEach(System.out::println);


        AccountType accountType =AccountType.SAVINGS;

        switch(accountType){
            case SAVINGS -> System.out.println("Savings account can interest on deposit");

            case CURRENT ->
                    System.out.println("Current account allows unlimited transactions");


            case LOAN ->
                    System.out.println("Provides a loan at the best interest");


            default ->
                    System.out.println("Unidentified profile, please login with a correct profile.");



        }

        System.out.println("\nAll Account Types:");

        for (AccountType type : AccountType.values()) {
            System.out.println(type + " - Interest Rate: " + type.getInterestRate() + "%");
        }

       InterestCalculator simpleInterest = (p, r, t) -> (p * r * t) / 100;
        InterestCalculator compoundInterest = (p, r, t) ->  p * Math.pow((1 + r / 100), t) - p;
//        List<TransactionProcessor> list= List.of(323,4535)};

    }
}