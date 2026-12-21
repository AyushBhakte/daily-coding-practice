package com.movie.repository;

import java.util.List;

import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.example.entity.Booking;
import com.example.entity.Customer;
import com.example.entity.Movies;
import com.example.main.Application;

public class Repository {
	// save Customer
	public void saveCustomer(Customer customer) {
		Transaction transaction = Application.session.beginTransaction();

		Application.session.persist(customer);
		transaction.commit();

	}

	// save Movie
	public void saveMovies(Movies movie) {
		Transaction transaction = Application.session.beginTransaction();

		Application.session.persist(movie);
		transaction.commit();

	}

	// save Booking
	public void saveBookings(Booking booking) {
		Transaction transaction = Application.session.beginTransaction();

		Application.session.persist(booking);
		transaction.commit();
	}

	// Get All Customers
	public void getAllCustomer() {

		String hql = "select c from Customer c";

		Query<Customer> query = Application.session.createQuery(hql, Customer.class);

		List<Customer> list = query.getResultList();

		for (Customer customer : list) {

			System.out.println(customer);
		}
	}

	// Get All Movies
	public void getAllMovies() {

		String hql = "select m from Movies m";

		Query<Movies> query = Application.session.createQuery(hql, Movies.class);

		List<Movies> list = query.getResultList();

		for (Movies movie : list) {

			System.out.println(movie);
		}
	}

	// Get All Bookings
	public void getAllBookings() {

		String hql = "select b from Booking b";

		Query<Booking> query = Application.session.createQuery(hql, Booking.class);

		List<Booking> list = query.getResultList();

		for (Booking booking : list) {

			System.out.println(booking);
		}

	}

	// Get Customer By Id
	public void getCustomerById(Integer id) {

		String hql = "select c from Customer c where c.customerId = :id";

		Query<Customer> query = Application.session.createQuery(hql, Customer.class);

		query.setParameter("id", id);

		Customer customer = query.getSingleResult();

		System.out.println(customer);
	}

	// delete Booking and Customer
	public void deleteCustomer(Integer id) {

	    Transaction transaction = Application.session.beginTransaction();

	    // Delete bookings of customer
	    String hql1 = "delete from Booking b where b.customer.customerId = :id";

	    Query query1 = Application.session.createQuery(hql1);

	    query1.setParameter("id", id);

	    query1.executeUpdate();


	    // Delete customer
	    String hql2 = "delete from Customer c where c.customerId = :id";

	    Query query2 = Application.session.createQuery(hql2);

	    query2.setParameter("id", id);

	    int result = query2.executeUpdate();

	    transaction.commit();

	    System.out.println(result + " Customer deleted");
	}
	
	// Delete Movie
	public void deleteMovies(Integer id) {

		Transaction transaction = Application.session.beginTransaction();

		String hql = "delete from Movies m where m.movieId = :id";

		Query query = Application.session.createQuery(hql);

		query.setParameter("id", id);

		int result = query.executeUpdate();

		transaction.commit();

		System.out.println(result + " Movie deleted");
	}

}
