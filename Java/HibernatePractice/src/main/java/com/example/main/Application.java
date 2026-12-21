package com.example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entity.ClothingBrands;

public class Application {

    public static void main(String[] args) {

        Configuration config =
                new Configuration().configure("hibernate.cfg.xml");

        SessionFactory sessionFactory =
                config.buildSessionFactory();

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        ClothingBrands clothes =
                new ClothingBrands(102, "Arrow", "Formal Shirt", 1500);

        session.persist(clothes);

        transaction.commit();

        session.close();
        sessionFactory.close();

        System.out.println(
                clothes.getName() + " Record inserted Successfully"
        );
    }
}