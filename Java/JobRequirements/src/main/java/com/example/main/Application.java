package com.example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entity.JobRequirements;

public class Application {

	public static void main(String[] args) 
	{
		Configuration config = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sessionFactory = config.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		// 1. Create first object
//		JobRequirements job = new JobRequirements();
//		
//		job.setDesignation("Accountant");
//		job.setSalary(3000);
//		job.setSkillsRequired("FA");
//		session.persist(job);
//
//		// 2. Create second object
//		JobRequirements job1 = new JobRequirements();
//		job1.setDesignation("Devloper");
//		job1.setSalary(2000);
//		job1.setSkillsRequired("Java");
//		session.persist(job1);
//		
		// 3. Fetch record with ID 2
		JobRequirements job2 = session.get(JobRequirements.class, 2);
		
		if(job2!=null) {
			System.out.println(job2);
		}
		else {
			System.out.println("job not found");
		}
		
		
		// 4. Update the record
//		if(job2 != null) {
//			job2.setDesignation("Developer");
//		    job2.setSalary(5000);
//		    job2.setSkillsRequired("Java, Spring");
//
//		    System.out.println("Updated successfully");
//		}
//		else {
//			System.out.println("job is not updated");
//		}
//		
		//5. Delete the record 
		if(job2 != null) {
			session.remove(job2);
			
		    System.out.println("Job deleted successfully");
		}
		else {
			System.out.println("job is not remove");
		}
		
		
		
		transaction.commit();
		session.close();
		sessionFactory.close();
		
	
	}

}

//1) Transient
//↓
//new JobRequirements()
//
//Object exists only in Java.
//Hibernate is NOT managing it.
//
//2) Persistent
//↓
//session.persist(job)
//OR
//session.get(JobRequirements.class, 2)
//
//Hibernate is managing the object.
//
//3) Detached
//↓
//session.close()
//
//Object still exists in Java,
//but Hibernate no longer manages it.
//
//4) Removed
//↓
//session.remove(job)
//
//Object is marked for deletion.
//After transaction.commit(),
//the record is deleted from the database.