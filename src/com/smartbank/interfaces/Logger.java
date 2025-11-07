package com.smartbank.interfaces;

public interface Logger {

    default void logInfo(String message){

    }

    static String format(String message){
        return message;
    }
}
