package com.example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entity.Aadhar;
import com.example.entity.Person;

public class Application {

	public static void main(String[] args) {
	
		Configuration config = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sessionFactory = config.buildSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		Transaction transaction = session.beginTransaction();
		
//		Person p1 = new Person("Rajesh",7218363596L);
//		Aadhar a1 = new Aadhar(721835396595L,"CSN","male","26 Dec",p1);
//
//		session.persist(a1);
//		session.persist(p1);
//		
//		transaction.commit();

		Person person = session.find(Person.class, 1);
		System.out.println(person.getName());
		System.out.println(person.getAadhar().getAadharNumber()+" "+person.getAadhar().getAddress());
		
		
		session.close();
	   	sessionFactory.close();

		
	}

}
