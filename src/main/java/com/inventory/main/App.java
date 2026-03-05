package com.inventory.main;

import org.hibernate.Session;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;
import com.inventory.loader.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class App
{
    public static void main(String[] args)
    {
        Session s=HibernateUtil.getSessionFactory().openSession();

        ProductDataLoader.loadSampleProducts(s);

        ProductDAO dao=new ProductDAO();

        Product p=dao.getProduct(1);

        if(p!=null)
        {
            System.out.println("Product Found: "+p.getName());
        }

        dao.updateProduct(1,850,12);

        dao.deleteProduct(5);

        System.out.println("Program Finished");

        s.close();
    }
}