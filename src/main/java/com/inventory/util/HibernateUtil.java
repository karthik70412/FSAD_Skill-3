package com.inventory.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.inventory.entity.Product;

public class HibernateUtil
{
    private static SessionFactory sf;

    static
    {
        sf=new Configuration()
                .configure()
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();
    }

    public static SessionFactory getSessionFactory()
    {
        return sf;
    }
}