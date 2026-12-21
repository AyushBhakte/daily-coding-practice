package com.example.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "vehcile_registration")

public class VehicleRegistration {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Pattern(
			regexp = "bike||car",
			message = "Type must be bike or car "
			)
	@Column(name = "type")
	private String type;
	
	@Column(name = "model")
	private String model;
	
	@Column(name = "color")
	private String color;
	
	@Min(value = 1, message = "At least one passenger seat needed")
	@Max(value = 7, message = "More than 7 passengers are not permitted")
	@Column(name = "noofPassengers")
	private Integer noofPassengers;
	
	@Column(name = "dateofPurchase")
	private LocalDate dateofPurchase;
	
	@Column(name = "registrationNumber", length =10)
	private String registrationNumber;
	
	
	public VehicleRegistration(String type, String model, String color, Integer noofPassengers,
			LocalDate dateofPurchase, String registrationNumber) {
		super();
		this.id = id;
		this.type = type;
		this.model = model;
		this.color = color;
		this.noofPassengers = noofPassengers;
		this.dateofPurchase = dateofPurchase;
		this.registrationNumber = registrationNumber;
	}
	
	
	public VehicleRegistration() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public Integer getNoofPassengers() {
		return noofPassengers;
	}
	public void setNoofPassengers(Integer noofPassengers) {
		this.noofPassengers = noofPassengers;
	}
	public LocalDate getDateofPurchase() {
		return dateofPurchase;
	}
	public void setDateofPurchase(LocalDate dateofPurchase) {
		this.dateofPurchase = dateofPurchase;
	}
	public String getRegistrationNumber() {
		return registrationNumber;
	}
	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
	

//	@Override
//	public String toString() {
//		return "VehicleRegistration [id=" + id + ", type=" + type + ", model=" + model + ", color=" + color
//				+ ", noofPassengers=" + noofPassengers + ", dateofPurchase=" + dateofPurchase + ", registrationNumber="
//				+ registrationNumber + "]";
//	}
	
	
	
}
