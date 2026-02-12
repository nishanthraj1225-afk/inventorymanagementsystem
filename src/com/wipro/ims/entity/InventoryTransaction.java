package com.wipro.ims.entity;

public class InventoryTransaction {
    private String transactionId;
    private String productId;
    private String transactionType;
    private int quantity;
    private String date;

    public InventoryTransaction(String transactionId, String productId,
                                String transactionType, int quantity, String date) {
        this.transactionId = transactionId;
        this.productId = productId;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.date = date;
    }

    public String getTransactionId() { return transactionId; }
    public String getProductId() { return productId; }
    public String getTransactionType() { return transactionType; }
    public int getQuantity() { return quantity; }
    public String getDate() { return date; }
}
