package com.example.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.example.Festivals;

public class Application {

    public static void main(String[] args) {

        // Load Hibernate configuration
        Configuration config = new Configuration()
                .configure("hibernate.cfg.xml");

        // Create SessionFactory
        SessionFactory sessionFactory = config.buildSessionFactory();

        // Open Session
        Session session = sessionFactory.openSession();

        // Begin Transaction
        Transaction transaction = session.beginTransaction();

        // Create Festival objects
        Festivals f1 = new Festivals(
                "Ganpati",
                "Festival of blessings and enjoyment",
                "September",
                "Ukdiche Modak"
        );

        Festivals f2 = new Festivals(
                "Navratri",
                "Garba Nights",
                "October",
                "Puran Poli"
        );

        Festivals f3 = new Festivals(
                "Janmashtami",
                "Celebration of Dahi Handi",
                "September",
                "Gopalkala"
        );

        Festivals f4 = new Festivals(
                "Makar Sankranti",
                "Skies Full of Kites",
                "January",
                "Til-Gul"
        );

        Festivals f5 = new Festivals(
                "Gudi Padwa",
                "Marathi New Year",
                "March",
                "Puran Poli"
        );

        Festivals f6 = new Festivals(
                "Holi",
                "Festival of Colors",
                "March",
                "Puran Poli"
        );

        Festivals f7 = new Festivals(
                "Dussehra",
                "Ravan Dahan",
                "October",
                "Shrikhand Puri"
        );

        Festivals f8 = new Festivals(
                "Nagpanchami",
                "Offer Milk to Snakes",
                "August",
                "Patolya"
        );

        Festivals f9 = new Festivals(
                "Maha Shivratri",
                "Festival of Love",
                "February",
                "Sweet Potato"
        );

        // Persist objects
//        session.persist(f1);
//        session.persist(f2);
//        session.persist(f3);
//        session.persist(f4);
//        session.persist(f5);
//        session.persist(f6);
//        session.persist(f7);
//        session.persist(f8);
//        session.persist(f9);

        // Commit transaction
        transaction.commit();
        
        // This query is used for fetching tables data
        // like select * form table;
        // Its an HQL query used to fetch 
//        String sql ="From Festivals";
//        //String sql = "select f from Festivals f";
//        Query<Festivals> query = session.createQuery(sql,Festivals.class);
//        
//        List<Festivals> fests = query.getResultList();
//        for(Festivals festivals : fests)
//        {
//        	System.out.println(festivals);
//        }
        
        // Fetch record by id
//        String hql = "from Festivals where id = :id";
//        Query<Festivals> query1 = session.createQuery(hql,Festivals.class);
//        query1.setParameter("id", 1);
//        Festivals fest = query1.uniqueResult();
//        System.out.println(fest);
//        
        // Select name description and month of all festivals
//      String hql = "select f.name,f.description,f.month from Festivals f";
//      Query<Object[]> query = session.createQuery(hql,Object[].class);
//      List<Object[]> list = query.getResultList();
//      for(Object[] festivals : list)
//      {
//      	System.out.println("Name: "+festivals[0]+",Description: "+festivals[1]+",Month: "+festivals[2]);
//      }

        //conditional 
//        String hql = "select f from Festivals f where f.month = :month";
//        Query<Festivals>query = session.createQuery(hql,Festivals.class);
//        query.setParameter("month", "march");
//        List<Festivals> list = query.getResultList();
//        for(Festivals fests : list) {
//        	System.out.println(fests);
//        }

        // get the count of all records using hql
//        String hql = "select count(id) from Festivals f";
//        Query<Long>query = session.createQuery(hql,Long.class);
//        Long result = query.getSingleResult();
//        	System.out.println(result);

        // fetch the festivals which are in september and march
//        String hql = "from Festivals f where f.month like :month or f.month like :month1";
//        //String hql="select F from festival f where f.month IN (:month , :month1);
//        Query<Festivals> query = session.createQuery(hql, Festivals.class);
//        query.setParameter("month", "%September%");
//        query.setParameter("month1", "%March%");
//
//        List<Festivals> results = query.list();
//
//        System.out.println("=== Festivals in September or March ===");
//        for (Festivals f : results) {
//            System.out.println(f);
//    }
        //fetch the name of festivals in ascending order
//        String hql = "select f from Festivals f order by f.name asc";
//        Query<Festivals> query = session.createQuery(hql, Festivals.class);
//  
//        List<Festivals> results = query.getResultList();
//  
//        System.out.println("=== All Festivals (sorted by name, ascending) ===");
//        
//        for (Festivals f : results) {
//            System.out.println(f);
//        }
  		
  		//Fetch the festivals who's id are in between 2-8
  		
//  		String hql = "Select f from Festivals f where f.id between 2 and 8 ";
//  		Query<Festivals>query=session.createQuery(hql,Festivals.class);
//  		List<Festivals>list=query.getResultList();
//  		for(Festivals fests : list) {
//  			System.out.println(fests);
//  		}
  		
  		//Fetch the festivals and concat the sweet and description and print the same along with name
  		
  		String hql = "select f.name, concat(f.sweets, ' ', f.description) as ds from Festivals f";

  		Query<Object[]> query = session.createQuery(hql, Object[].class);

  		List<Object[]> list = query.getResultList();

  		for (Object[] row : list) {
  		    System.out.println("Name: " + row[0]);
  		    System.out.println("Sweets + Description: " + row[1]);
		}
  		
        // Close session
        session.close();

        // Close SessionFactory
        sessionFactory.close();

        System.out.println("Festival data inserted successfully!");

    }
}