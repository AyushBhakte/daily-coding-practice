package com.example.repository;

import org.hibernate.Transaction;

import com.example.entity.VehicleRegistration;
import com.example.main.Application;

public class Repository {

	public void saveDate(VehicleRegistration vehicle) {
		
		Transaction transaction = Application.session.beginTransaction();

		Application.session.persist(vehicle);
		transaction.commit();


	}
	
	public void findById(Integer id)
	{
		VehicleRegistration vehicleRegistration = 
				Application.session.find(VehicleRegistration.class, id);
		System.out.println(vehicleRegistration);
	}
	
	public void update(VehicleRegistration vehicle) {
		Transaction transaction = Application.session.beginTransaction();
		VehicleRegistration vehicleRegistration = 
				Application.session.find(VehicleRegistration.class,vehicle.getId());
		vehicleRegistration.setColor(vehicle.getColor());
		vehicleRegistration.setModel(vehicle.getColor());
		transaction.commit();
	}
	
	public void delete(Integer id) {
		Transaction transaction = Application.session.beginTransaction();
		VehicleRegistration registration = 
				Application.session.find(VehicleRegistration.class, id);
		Application.session.remove(registration);
		transaction.commit();
	
	}
}
