package com.wipro.ims.service;

import java.util.ArrayList;
import java.time.LocalDate;
import com.wipro.ims.entity.*;
import com.wipro.ims.util.*;

public class InventoryService {

    private ArrayList<Product> products;
    private ArrayList<InventoryTransaction> transactions;
    private int transactionCounter = 1001;

    public InventoryService(ArrayList<Product> products,
                            ArrayList<InventoryTransaction> transactions) {
        this.products = products;
        this.transactions = transactions;
    }

    public boolean validateProduct(String productId) throws InvalidProductException {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                return true;
            }
        }
        throw new InvalidProductException();
    }

    public Product getProduct(String productId) throws InvalidProductException {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                return p;
            }
        }
        throw new InvalidProductException();
    }

    public InventoryTransaction purchaseStock(String productId, int qty)
            throws TransactionException, InvalidProductException {

        if (qty <= 0) {
            throw new TransactionException();
        }

        Product product = getProduct(productId);
        product.setQuantityAvailable(product.getQuantityAvailable() + qty);

        InventoryTransaction tx = new InventoryTransaction(
                "T" + transactionCounter++,
                productId,
                "PURCHASE",
                qty,
                LocalDate.now().toString()
        );

        transactions.add(tx);
        return tx;
    }

    public InventoryTransaction sellStock(String productId, int qty)
            throws InsufficientStockException, TransactionException, InvalidProductException {

        if (qty <= 0) {
            throw new TransactionException();
        }

        Product product = getProduct(productId);

        if (product.getQuantityAvailable() < qty) {
            throw new InsufficientStockException();
        }

        product.setQuantityAvailable(product.getQuantityAvailable() - qty);

        InventoryTransaction tx = new InventoryTransaction(
                "T" + transactionCounter++,
                productId,
                "SALE",
                qty,
                LocalDate.now().toString()
        );

        transactions.add(tx);
        return tx;
    }

    public void printStockSummary() {
        for (Product p : products) {
            System.out.println(p.getProductId() + " | " +
                               p.getProductName() + " | Stock: " +
                               p.getQuantityAvailable());
        }
    }

    public void printTransactionHistory(String productId) {
        for (InventoryTransaction t : transactions) {
            if (t.getProductId().equals(productId)) {
                System.out.println(t.getTransactionId() + " | " +
                                   t.getTransactionType() + " | Qty: " +
                                   t.getQuantity() + " | Date: " +
                                   t.getDate());
            }
        }
    }
}
