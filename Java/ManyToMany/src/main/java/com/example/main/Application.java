package com.example.main;

import java.time.LocalDate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.List;
//import org.hibernate.mapping.List;

import com.example.entity.Order;
import com.example.entity.Product;

public class Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Configuration config = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sessionFactory = config.buildSessionFactory();
		Session session = sessionFactory.openSession();
//		Transaction transaction = session.beginTransaction();
//		
//		Product p1 = new Product("Parle-G",5D);
//		Product p2 = new Product("Colgate",20D);
//		Product p3 = new Product("Kurkure",10D);
//		Product p4 = new Product("Wheel Powder",50D);
//		Product p5 = new Product("Basmati Biryani Rice",120D);
//		Product p6 = new Product("Aul Doodh",56D);
//		Product p7 = new Product("Sugar",60D);
//		Product p8 = new Product("Wagh Bakri",75D);
//		Product p9 = new Product("Yeppi",20D);
//		Product p10 = new Product("Pohe",60D);
//		
//		Order o1 = new Order("Ketaki",LocalDate.of(2026, 9, 29),"Pune");
//		Order o2 = new Order("Prajakta",LocalDate.now(),"Pune");
//		Order o3 = new Order("Shreya",LocalDate.of(2024, 2, 29),"Amravati");
//		Order o4 = new Order("Praful",LocalDate.of(2026, 1, 28),"Nashik");
//		Order o5 = new Order("Pranali",LocalDate.of(2022, 9, 1),"Mumbai");
//		Order o6 = new Order("Ketaki",LocalDate.of(2026, 9, 29),"Pune");
//		Order o7 = new Order("Ketaki",LocalDate.of(2026, 9, 29),"Pune");		
//		
////		o1.setProducts(List.of(p10,p3,p5));
////		o2.setProducts(List.of(p9,p6));
////		o3.setProducts(List.of(p3,p9));
////		o4.setProducts(List.of(p1,p9));
////
////		o5.setProducts(List.of(p2,p6,p9));
//		
//		p1.getOrders().add(o4);
//		p2.getOrders().add(o5);
//		p3.getOrders().add(o1);
//		p3.getOrders().add(o3);
//		p5.getOrders().add(o1);
//		p6.getOrders().add(o2);
//		p9.getOrders().add(o2);
//		p9.getOrders().add(o3);
//		p9.getOrders().add(o4);
//		p9.getOrders().add(o5);
//		
//		o1.getProducts().add(p10);
//		o1.getProducts().add(p3);
//		o1.getProducts().add(p5);
//		
//
//		o2.getProducts().add(p9);
//		o2.getProducts().add(p6);
//		
//		o3.getProducts().add(p3);
//		o3.getProducts().add(p9);
//
//		o4.getProducts().add(p1);
//		o4.getProducts().add(p9);
//
//		o5.getProducts().add(p2);
//		o5.getProducts().add(p6);
//		o5.getProducts().add(p9);	
//		
//		session.persist(p1);
//		session.persist(p2);
//		session.persist(p3);
//		session.persist(p4);
//		session.persist(p5);
//		session.persist(p6);
//		session.persist(p7);
//		session.persist(p8);
//		session.persist(p9);
//		session.persist(p10);
//		
//		session.persist(o1);
//		session.persist(o2);
//		session.persist(o3);
//		session.persist(o4);
//		session.persist(o5);
//		
//		transaction.commit();
//	
		Order order = session.find(Order.class, 1);		
		System.out.println(order.getCutomerName());
//		System.out.println(order.getProducts());
		System.out.println(order.getProducts().get(1).getProductName());
		
		session.close();
		sessionFactory.close();
	
	}

}
