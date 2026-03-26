package com.klu.hibernate_skill3;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        // --------------------------------------------------
        // 3(a) Sort by price - Ascending
        System.out.println("\n--- Price Ascending ---");
        Query<Product> q1 = session.createQuery(
                "from Product p order by p.price asc", Product.class);
        q1.getResultList().forEach(System.out::println);

        // 3(b) Sort by price - Descending
        System.out.println("\n--- Price Descending ---");
        Query<Product> q2 = session.createQuery(
                "from Product p order by p.price desc", Product.class);
        q2.getResultList().forEach(System.out::println);

        // --------------------------------------------------
        // 4. Sort by quantity (highest first)
        System.out.println("\n--- Quantity Highest First ---");
        Query<Product> q3 = session.createQuery(
                "from Product p order by p.quantity desc", Product.class);
        q3.getResultList().forEach(System.out::println);

        // --------------------------------------------------
        // 5(a) Pagination - First 3 products
        System.out.println("\n--- First 3 Products ---");
        Query<Product> q4 = session.createQuery("from Product", Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);
        q4.getResultList().forEach(System.out::println);

        // 5(b) Pagination - Next 3 products
        System.out.println("\n--- Next 3 Products ---");
        Query<Product> q5 = session.createQuery("from Product", Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);
        q5.getResultList().forEach(System.out::println);

        // --------------------------------------------------
        // 6(a) Count total products
        Long total = session.createQuery(
                "select count(p) from Product p", Long.class).getSingleResult();
        System.out.println("\nTotal Products: " + total);

        // 6(b) Count products where quantity > 0
        Long countQty = session.createQuery(
                "select count(p) from Product p where p.quantity > 0",
                Long.class).getSingleResult();
        System.out.println("Products with quantity > 0: " + countQty);

        // 6(c) Count grouped by description
        System.out.println("\n--- Count Grouped by Description ---");
        List<Object[]> groupCount = session.createQuery(
                "select p.description, count(p) from Product p group by p.description")
                .getResultList();

        for (Object[] row : groupCount) {
            System.out.println(row[0] + " -> " + row[1]);
        }

        // 6(d) Min & Max price
        Object[] minMax = (Object[]) session.createQuery(
                "select min(p.price), max(p.price) from Product p")
                .getSingleResult();
        System.out.println("\nMin Price: " + minMax[0]);
        System.out.println("Max Price: " + minMax[1]);

        // --------------------------------------------------
        // 7. Group by description
        System.out.println("\n--- Products Grouped by Description ---");
        List<Object[]> groupDesc = session.createQuery(
                "select p.description, p.name from Product p group by p.description, p.name")
                .getResultList();

        for (Object[] row : groupDesc) {
            System.out.println(row[0] + " -> " + row[1]);
        }

        // --------------------------------------------------
        // 8. Filter products by price range
        System.out.println("\n--- Price Between 1000 and 40000 ---");
        Query<Product> q6 = session.createQuery(
                "from Product p where p.price between 1000 and 40000",
                Product.class);
        q6.getResultList().forEach(System.out::println);

        // --------------------------------------------------
        // 9(a) Names starting with 'L'
        System.out.println("\n--- Names starting with L ---");
        session.createQuery(
                "from Product p where p.name like 'L%'",
                Product.class).getResultList().forEach(System.out::println);

        // 9(b) Names ending with 'e'
        System.out.println("\n--- Names ending with e ---");
        session.createQuery(
                "from Product p where p.name like '%e'",
                Product.class).getResultList().forEach(System.out::println);

        // 9(c) Names containing 'top'
        System.out.println("\n--- Names containing 'top' ---");
        session.createQuery(
                "from Product p where p.name like '%top%'",
                Product.class).getResultList().forEach(System.out::println);

        // 9(d) Names with exact length = 3
        System.out.println("\n--- Names with length = 3 ---");
        session.createQuery(
                "from Product p where length(p.name) = 3",
                Product.class).getResultList().forEach(System.out::println);

        session.close();
        factory.close();
    }
}
