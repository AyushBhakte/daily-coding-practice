package com.example.main;

import java.time.LocalDate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.example.entity.VehicleRegistration;
import com.example.repository.Repository;

public class Application {
	
	public static Session session;
	public static void main(String[] args) {
		
		Repository repo = new Repository();
		Configuration config = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sessionFactory = config.buildSessionFactory();
		session = sessionFactory.openSession();
		
//		VehicleRegistration v1 = new VehicleRegistration("bike","s1000 rr","black",
	//								3,LocalDate.now(),"Mh12ms1000");
		VehicleRegistration v2 = new VehicleRegistration("bike","Ninja","Green",
				2,LocalDate.now(),"Mh12zz1000");
//		repo.saveDate(v1);
//		repo.saveDate(v2);
		
//		repo.findById(1);
		
		v2.setId(1);
		repo.update(v2);
//		repo.delete(1);
	}

}
