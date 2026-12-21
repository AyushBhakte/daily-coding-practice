package com.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Aadhar {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "aadhar_id")
	private Integer id;
	@Column(name = "aadhar_number")
	private Long AadharNumber;
	@Column(name = "address")
	private String address;
	@Column(name = "gender")
	private String gender;
	@Column(name = "date_of_birth")
	private String dob;
	
	@OneToOne
	@JoinColumn(name = "person_id",unique=true)
	private Person person;

	public Aadhar() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Aadhar( Long aadharNumber, String address, String gender, String dob, Person person) {
		super();
		//this.id = id;
		AadharNumber = aadharNumber;
		this.address = address;
		this.gender = gender;
		this.dob = dob;
		this.person = person;
	}

	@Override
	public String toString() {
		return "Aadhar [id=" + id + ", AadharNumber=" + AadharNumber + ", address=" + address + ", gender=" + gender
				+ ", dob=" + dob + ", person=" + person + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Long getAadharNumber() {
		return AadharNumber;
	}

	public void setAadharNumber(Long aadharNumber) {
		AadharNumber = aadharNumber;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}
	
	
}
