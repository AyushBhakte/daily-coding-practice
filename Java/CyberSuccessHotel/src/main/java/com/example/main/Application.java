package com.example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entity.Menu;

public class Application {

	public static void main(String[] args) {
		Configuration config = new Configuration().configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = config.buildSessionFactory();
	    
        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();
        
        Menu m1 = new Menu(
        		"Ukidicha Modak",
        	    50.00,
        	    "coconut grated sweet dish, covered with rice flour"
        	);

        	session.persist(m1); 
        session.persist(m1);
        transaction.commit();
        session.clear();
        sessionFactory.close();
        
	}

}
