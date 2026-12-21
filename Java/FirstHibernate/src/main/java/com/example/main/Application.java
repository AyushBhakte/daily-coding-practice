package com.example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entity.Trainers;

public class Application {

	public static void main(String[] args) 
	{
		Configuration config = new Configuration().configure("hibernate.cfg.xml");
		
		SessionFactory SessionFactory = config.buildSessionFactory();
		
		Session session = SessionFactory.openSession();
		
		Transaction transaction = session.beginTransaction();
		
		Trainers trainer = new Trainers(101,"Swapnil sir",20000,8,"SQL",5);
		
		session.persist(trainer);
		
		transaction.commit();
		
		session.close();
		
		SessionFactory.close();
		
		System.out.println(trainer.getTname()+"Record inserted Successfully");
		
	
	}

}
