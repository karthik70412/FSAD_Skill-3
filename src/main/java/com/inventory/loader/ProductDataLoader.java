package com.inventory.loader;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.inventory.entity.Product;

public class ProductDataLoader
{
    public static void loadSampleProducts(Session s)
    {
        Transaction t=s.beginTransaction();

        s.persist(new Product("Laptop",899.99,15,"Electronics"));
        s.persist(new Product("Mouse",25.50,50,"Electronics"));
        s.persist(new Product("Keyboard",45.00,30,"Electronics"));
        s.persist(new Product("Monitor",299.99,20,"Electronics"));
        s.persist(new Product("Desk Chair",150.00,0,"Furniture"));

        t.commit();

        System.out.println("Sample products added");
    }
}