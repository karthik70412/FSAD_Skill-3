package com.inventory.entity;

import jakarta.persistence.*;

@Entity
@Table(name="products")
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private double price;
    private int quantity;
    private String category;

    public Product(){}

    public Product(String name,double price,int quantity,String category)
    {
        this.name=name;
        this.price=price;
        this.quantity=quantity;
        this.category=category;
    }

    public int getId(){ return id; }

    public String getName(){ return name; }

    public double getPrice(){ return price; }

    public int getQuantity(){ return quantity; }

    public String getCategory(){ return category; }

    public void setPrice(double price){ this.price=price; }

    public void setQuantity(int quantity){ this.quantity=quantity; }
}