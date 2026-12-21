package com.example.main;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entity.Booking;
import com.example.entity.Customer;
import com.example.entity.Movies;
import com.movie.repository.Repository;

import jakarta.persistence.Query;

public class Application {
	public static Session session;
	public static void main(String[] args) {
		
		Configuration config = new Configuration().configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = config.buildSessionFactory();
	    
        session = sessionFactory.openSession();
        
        // for Customer
          Repository repo = new Repository();
//        Customer c1 = new Customer("Vidya","Vidya56@gmail.com","junnar");
//        Customer c2 = new Customer("Rakesh","rakesh56@gmail.com","Nagpur");
//        repo.saveCustomer(c1);
//        repo.saveCustomer(c2);
//        
        // for Movies
//        Movies m1 = new Movies("Avengers","Action",350D);
//        repo.saveMovies(m1);
//        
//        // for Bookings
//        
//        Booking b1 = new Booking(LocalDate.of(2026, 9, 18),6,1900D,c1,m1);
//        repo.saveBookings(b1);
//        
//        // Get All Cutomer
//        repo.getAllCustomer();

        // Get All Movies
//        repo.getAllMovies();
        
        // get All Bookings
//        repo.getAllBookings();
       
        // get customer by id
//        Repository repo = new Repository();

//        repo.getCustomerById(2);
       
        // delete customer  
          repo.deleteCustomer(1);
          
          //delete Movies
      //    repo.deleteMovies(2);
        
        
        
        session.close();
	   	sessionFactory.close();
	}
} 
























//        Movies m1 = new Movies("Toxic","action",350D);
//        Movies m2 = new Movies("hanumanAnsh","Devotional",300D);
//        Movies m3 = new Movies("Mirzapur","Crime",400D);
//        Movies m4 = new Movies("Haiwan","Thriller",250D);
//        Movies m5 = new Movies("Kanchana","Horror",500D);
//        
//        session.persist(m1);
//        session.persist(m2);
//        session.persist(m3);
//        session.persist(m4);
//        session.persist(m5);
//
//        Customer c1 = new Customer("Rajesh","rajesh56@gmail.com","CSN");
//        Customer c2 = new Customer("Ayush","ayush86@gmail.com","Nagpur");
//        Customer c3 = new Customer("Alpesh","alpesh96@gmail.com","Pune");
//        Customer c4 = new Customer("Chandan","chandan16@gmail.com","Wardha");
//        Customer c5 = new Customer("Rakesh","rakesh86@gmail.com","Nashik");
//        
//        session.persist(c1);
//        session.persist(c2);
//        session.persist(c3);
//        session.persist(c4);
//        session.persist(c5);
//
//        
//          Booking b1 = new Booking(LocalDate.of(2026, 9, 9),4,2400D,c1,m5);
//          Booking b2 = new Booking(LocalDate.of(2026, 10, 02),2,800D,c2,m3);
//          Booking b3 = new Booking(LocalDate.of(2026, 05, 03),2,1200D,c3,m5);
//          Booking b4 = new Booking(LocalDate.of(2026, 2, 11),4,1400D,c4,m1);
//          Booking b5 = new Booking(LocalDate.of(2026, 2, 14),4,1200D,c5,m2);
//          Booking b6 = new Booking(LocalDate.of(2026, 5, 9),1,500D,c5,m4);
//          Booking b7 = new Booking(LocalDate.of(2026, 9, 9),1,600D,c4,m2);
//          Booking b8 = new Booking(LocalDate.of(2026, 9, 9),4,1200D,c3,m2);
//          Booking b9 = new Booking(LocalDate.of(2026, 9, 9),3,1050D,c2,m1);
//          Booking b10 = new Booking(LocalDate.of(2026, 9, 9),2,500D,c1,m4);
//                    
//          session.persist(b1);
//          session.persist(b2);
//          session.persist(b3);
//          session.persist(b4);
//          session.persist(b5);
//          session.persist(b6);
//          session.persist(b7);
//          session.persist(b8);
//          session.persist(b9);
//          session.persist(b10);
          
//          String hql = "Select c.customerName, b.bookingDate from Booking b " +
//  		  		"join b.customer c";          
//          Query query = session.createQuery(hql,Object[].class);
//          List<Object[]> list = query.getResultList();
//          for(Object[] objects : list) {
//        	  Booking book =(Booking)obj[0];
//        	  Customer customer = (Customer))
//          }

          
          
//         String hql = "Select c.customerName, b.bookingDate from Booking b " +
//        		  		"join b.customer c";          
//          Query query = session.createQuery(hql,Object[].class);
//          List<Object[]> list = query.getResultList();
//          for(Object[] objects : list) {
//        	  System.out.println(objects[0]+" "+objects[1]);
//          }
//          Query<Object[]> query = session.createQuery(hql, Object[].class);
//
//          List<Object[]> list = query.getResultList();
//
//          for (Object[] obj : list) {
//
//              String customerName = (String) obj[0];
//              LocalDate bookingDate = (LocalDate) obj[1];
//
//              System.out.println(customerName);
//              System.out.println(bookingDate);
//              System.out.println("----------------");
//          }
          
//          task 1:-fetch all records from customer and bookings
//          String hql = "from Booking b join fetch b.customer";
//
//          Query query = session.createQuery(hql, Booking.class);
//
//          List<Booking> list = query.getResultList();
//
//          for (Booking booking : list) {
//              System.out.println("Booking: " + booking);
//              System.out.println("Customer: " + booking.getCustomer());
//              System.out.println("--------------------");
//          }
          
//          task 2:-display all records from cutomer,movies and booking
//          whose total booking amount is greater than 2000
//          String hql = "from Booking b " +
//                  "join fetch b.customer " +
//                  "join fetch b.movie " +
//                  "where b.totalAmount > 2000";
//
//     Query query = session.createQuery(hql, Booking.class);
//
//     List<Booking> list = query.getResultList();
//
//     for (Booking booking : list) {
//
//         System.out.println("Booking: " + booking);
//         System.out.println("Customer: " + booking.getCustomer());
//         System.out.println("Movie: " + booking.getMovie());
//
//         System.out.println("--------------------");
//     }

//       task 3->display customer id,customer name , city,total amount and number of movies
//       from customer, movies and booking whose total booking amount is greater than 2000 
//        String hql = "select c.customerId, c.customerName, c.city, "+
//        				"sum(b.totalAmount), count(b.movie) " +
//        				"from Booking b " +
//        				"join b.customer c " +
//        				"join b.movie m " +
//        				"group by customerId, c.customerName, c.city "+
//        				"having sum(b.totalAmount) > 2000";
//        
//        Query query = session.createQuery(hql, Object[].class);
//        List<Object[]> list = query.getResultList();
//        		for(Object[]obj : list) {
//        			System.out.println("Customer ID : "+obj[0]);
//        			System.out.println("Customer Name : "+obj[1]);
//        			System.out.println("City : "+obj[2]);
//        			System.out.println("Total Amount : "+obj[3]);
//        			System.out.println("No. of Movies : "+obj[4]);
//        			System.out.println("----------");
//        		
//        		}

//        Task 4 -> 	Display Movie Name, genre, No of bookings per movie 
//        			and total Number of customer who have booked 
//        			that movie along with total revenue generated
//        			by the movie
//        String hql = "select m.movieName, m.genre, " +
//        			"count(b.bookingId), " +
//        			"count(distinct c.customerId), " +
//        			"sum(b.totalAmount) " +
//        			"from Booking b " +
//        			"join b.movie m " +
//        			"join b.customer c " +
//        			"group by m.movieId, m.movieName, m.genre";
//        
//        Query query = session.createQuery(hql, Object[].class);
//
//        List<Object[]> list = query.getResultList();
//
//        for (Object[] obj : list) {
//
//            System.out.println("Movie Name : " + obj[0]);
//            System.out.println("Genre : " + obj[1]);
//            System.out.println("No. of Bookings : " + obj[2]);
//            System.out.println("No. of Customers : " + obj[3]);
//            System.out.println("Total Revenue : " + obj[4]);
//            System.out.println("-------------------------");
//        }
////        
//        transaction.commit();
//        session.close();
        

