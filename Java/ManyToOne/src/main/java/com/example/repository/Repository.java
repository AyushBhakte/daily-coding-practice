package com.example.repository;

import org.hibernate.Transaction;

import com.example.entity.Brand;
import com.example.entity.Car;
import com.example.main.Application;

public class Repository {

    public void saveCar(Car car) {

        Transaction transaction = Application.session.beginTransaction();

        Application.session.persist(car);

        transaction.commit();
    }

    public void saveBrand(Brand brand) {

        Transaction transaction = Application.session.beginTransaction();

        Application.session.persist(brand);

        transaction.commit();
    }
}