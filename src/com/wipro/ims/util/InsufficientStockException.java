package com.wipro.ims.util;

public class InsufficientStockException extends Exception {
    public String toString() {
        return "Insufficient stock available for sale.";
    }
}
