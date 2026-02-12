package com.wipro.ims.util;

public class InvalidProductException extends Exception {
    public String toString() {
        return "Invalid Product ID. Product does not exist.";
    }
}
