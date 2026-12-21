package com.example.main;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.example.entity.Brand;
import com.example.entity.Car;
import com.example.repository.Repository;

public class Application {

    public static Session session;

    public static void main(String[] args) {

        Configuration config = new Configuration().configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = config.buildSessionFactory();

        session = sessionFactory.openSession();

        Repository repo = new Repository();

        
//        Brand b1 = new Brand("Mahindra");
//        Brand b2 = new Brand("Tata");
//        Brand b3 = new Brand("Hyundai");
//        Brand b4 = new Brand("Toyota");
//        Brand b5 = new Brand("Honda");
//        Brand b6 = new Brand("BMW");
//
//        Car c1 = new Car("Xuv 300", "Black", 20000000.87, "Petrol", b1);
//        Car c2 = new Car("Scorpio", "White", 2200000.00, "Diesel", b1);
//
//        Car c3 = new Car("Safari", "Blue", 1200000.00, "Petrol", b2);
//        Car c4 = new Car("Punch", "Grey", 1900000.00, "Diesel", b2);
//
//        Car c5 = new Car("Kylaq", "White", 1700000.00, "Petrol", b3);
//        Car c6 = new Car("Pajero", "Black", 4200000.00, "Diesel", b4);
//
//        repo.saveBrand(b1);
//        repo.saveCar(c1);
//        repo.saveCar(c2);
//
//        repo.saveBrand(b2);
//        repo.saveCar(c3);
//        repo.saveCar(c4);
//
//        repo.saveBrand(b3);
//        repo.saveCar(c5);
//
//        repo.saveBrand(b4);
//        repo.saveCar(c6);
//
//        repo.saveBrand(b5);
//        repo.saveBrand(b6);
        

        Brand brand = session.find(Brand.class, 5);

        if (brand != null) {

            for (Car car : brand.getCar()) {
                System.out.println(car);
            }

            List<Car> cars = brand.getCar();

            Map<Integer, Car> carMap = cars.stream()
                    .collect(Collectors.toMap(Car::getId, car -> car));
            
            
            List<Car> z4 = cars.stream()
                    .filter(c -> c.getId().equals(5))
                    .collect(Collectors.toList());

            System.out.println("Records into list: " + z4);

            if (!z4.isEmpty()) {
                brand.getCar().remove(z4.get(0));
            }
            
            
            
                
//            Car car = carMap.get(2);
//
//            if (car != null) {
//                brand.getCar().remove(car);
//            }

        } else {

            System.out.println("Brand not found");

        }

        session.close();

        sessionFactory.close();
    }
}