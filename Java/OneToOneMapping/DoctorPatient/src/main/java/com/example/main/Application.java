package com.example.main;

import com.example.entity.Doctor;
import com.example.entity.Patient;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Application {

	public static void main(String[] args) {
		
		EntityManagerFactory  emf=  Persistence.createEntityManagerFactory("myPersistenceUnit");

		EntityManager entityManager = emf.createEntityManager();
		
		EntityTransaction transaction = entityManager.getTransaction();
		
		Doctor d1 = new Doctor("Dr,Hathi","MBBS");
		
		Doctor d2 = new Doctor("Dr.Rajesh","Dentist");
		
		Doctor d3 = new Doctor("Dr.Akash","Surgon");
		
	    Patient p1 = new Patient("Swati",22);
	    
	    Patient p2 = new Patient("Pranali",21);
	    
	    Patient p3 = new Patient("Shivam",22);
	    
	    Patient p4 = new Patient("Riya",22);
	    
	    Patient p5 = new Patient("Sachin",22);

	    
	    
	    
	    d1.getPatients().add(p2);
	    d1.getPatients().add(p3);
	    
	    d2.getPatients().add(p4);
	    d2.getPatients().add(p3);
	    
	    d3.getPatients().add(p5);
	    d3.getPatients().add(p1);
	    d3.getPatients().add(p2);
	    
	    p1.getDoctors().add(d3);
	    p1.getDoctors().add(d2);
	    
	    p2.getDoctors().add(d3);
	    p2.getDoctors().add(d1);
	    
	    p3.getDoctors().add(d3);
	    p3.getDoctors().add(d1);
	    
	    p4.getDoctors().add(d3);
	    p4.getDoctors().add(d2);
	    
	    p5.getDoctors().add(d3);
	    p5.getDoctors().add(d1);
	    
	    transaction.begin();
	    
	    entityManager.persist(d1);
	    entityManager.persist(d2);
	    entityManager.persist(d3);
	    transaction.commit();
	    
	    entityManager.close();
	    emf.close();
	    




	    
	    


		
		
	}

}
