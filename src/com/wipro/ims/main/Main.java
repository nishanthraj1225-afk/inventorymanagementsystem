package com.wipro.ims.main;

import java.util.ArrayList;
import com.wipro.ims.entity.*;
import com.wipro.ims.service.InventoryService;
import com.wipro.ims.util.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("P001", "Laptop", "Electronics", 55000, 20));
        products.add(new Product("P002", "Wireless Mouse", "Electronics", 700, 50));
        products.add(new Product("P003", "Rice Bag 25kg", "Grocery", 1200, 10));

        ArrayList<InventoryTransaction> transactions = new ArrayList<>();
        InventoryService service = new InventoryService(products, transactions);

        try {
            InventoryTransaction t1 = service.purchaseStock("P001", 5);
            System.out.println("Purchase successful: " + t1.getTransactionId());

            InventoryTransaction t2 = service.sellStock("P003", 3);
            System.out.println("Sale successful: " + t2.getTransactionId());

            System.out.println("\n--- Stock Summary ---");
            service.printStockSummary();

            System.out.println("\n--- Transaction History for P001 ---");
            service.printTransactionHistory("P001");

        } catch (InvalidProductException | InsufficientStockException | TransactionException e) {
            System.out.println(e);
        }
    }
}
