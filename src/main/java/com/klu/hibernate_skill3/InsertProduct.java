package com.klu.hibernate_skill3;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 60000, 10));
        session.save(new Product("Mobile", "Electronics", 30000, 15));
        session.save(new Product("Chair", "Furniture", 3000, 20));
        session.save(new Product("Table", "Furniture", 8000, 5));
        session.save(new Product("Pen", "Stationery", 20, 100));
        session.save(new Product("Notebook", "Stationery", 80, 50));

        tx.commit();
        session.close();

        System.out.println("✅ Products inserted successfully");
    }
}
