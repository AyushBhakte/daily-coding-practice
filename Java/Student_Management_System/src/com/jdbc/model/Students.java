package com.jdbc.model;

public class Students {
	   private int id;
	   private String name;
	   private String course;
	   private double fee;
	   private String city;
	   public Students() {
		super();
	   }
	   public Students(String name, String course, double fee, String city) {
		super();

		this.name = name;
		this.course = course;
		this.fee = fee;
		this.city = city;
	   }
	   public int getId() {
		return id;
	   }
	   public void setId(int id) {
		this.id = id;
	   }
	   public String getName() {
		return name;
	   }
	   public void setName(String name) {
		this.name = name;
	   }
	   public String getCourse() {
		return course;
	   }
	   public void setCourse(String course) {
		this.course = course;
	   }
	   public double getFee() {
		return fee;
	   }
	   public void setFee(double fee) {
		this.fee = fee;
	   }
	   public String getCity() {
		return city;
	   }
	   public void setCity(String city) {
		this.city = city;
	   }
	   
	   
	   
	   
	}

