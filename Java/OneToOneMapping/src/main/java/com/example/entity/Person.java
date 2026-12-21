package com.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Person 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name= "person_id")
	private Integer id;
	@Column(name= "person_name")
	private String name;
	@Column(name= "mobile_number")
	private Long mobileNumber;
	
	@OneToOne(mappedBy = "person")
	private Aadhar aadhar;

	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Person(String name, Long mobileNumber) {
		super();
		this.name = name;
		this.mobileNumber = mobileNumber;
	}

	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", mobileNumber=" + mobileNumber + ", aadhar=" + aadhar + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public Aadhar getAadhar() {
		return aadhar;
	}

	public void setAadhar(Aadhar aadhar) {
		this.aadhar = aadhar;
	}
	
	
	
}
