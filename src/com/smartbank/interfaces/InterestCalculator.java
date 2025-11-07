package com.smartbank.interfaces;

@FunctionalInterface
public interface InterestCalculator {
    double calculate(double principal, double rate, int years);

}
