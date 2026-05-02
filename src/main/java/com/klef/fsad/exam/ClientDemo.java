package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {


        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();


        Transaction tx1 = session.beginTransaction();

        Product p1 = new Product("Laptop", "Gaming Laptop", new Date(), "Available", 75000);
        Product p2 = new Product("Mobile", "Android Smartphone", new Date(), "Available", 25000);
        Product p3 = new Product("Headphones", "Wireless Headphones", new Date(), "Out of Stock", 3000);
        Product p4 = new Product("Smart Watch", "Fitness Watch", new Date(), "Available", 5000);

        session.save(p1);
        session.save(p2);
        session.save(p3);
        session.save(p4);

        tx1.commit();
        System.out.println("Products Inserted Successfully!");


        Transaction tx2 = session.beginTransaction();

        int updateId = p2.getId(); 

        Product existingProduct = session.get(Product.class, updateId);

        if (existingProduct != null) {
            existingProduct.setName("Updated Mobile");
            existingProduct.setStatus("Out of Stock");

            session.update(existingProduct);
            System.out.println("Product Updated Successfully!");
        } else {
            System.out.println("Product Not Found!");
        }

        tx2.commit();

        // Close resources
        session.close();
        factory.close();
    }
}