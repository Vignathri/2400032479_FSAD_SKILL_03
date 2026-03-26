package com.klu.hibernate_skill3;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLQueries {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // Sort by price ASC
        Query<Product> q1 =
            session.createQuery("from Product p order by p.price asc", Product.class);
        System.out.println("Price Ascending:");
        q1.list().forEach(System.out::println);

        // Sort by quantity DESC
        Query<Product> q2 =
            session.createQuery("from Product p order by p.quantity desc", Product.class);
        System.out.println("\nQuantity Descending:");
        q2.list().forEach(System.out::println);

        // Pagination - first 3
        Query<Product> q3 =
            session.createQuery("from Product", Product.class);
        q3.setFirstResult(0);
        q3.setMaxResults(3);
        System.out.println("\nFirst 3 Products:");
        q3.list().forEach(System.out::println);

        // Count products
        Query<Long> q4 =
            session.createQuery("select count(p) from Product p", Long.class);
        System.out.println("\nTotal Products: " + q4.uniqueResult());

        session.close();
    }
}
