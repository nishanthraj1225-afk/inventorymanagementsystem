package com.wipro.ims.util;

public class TransactionException extends Exception {
    public String toString() {
        return "Transaction failed due to invalid data or quantity.";
    }
}
