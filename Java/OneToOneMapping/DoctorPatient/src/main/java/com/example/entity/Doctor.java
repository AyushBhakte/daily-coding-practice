package com.example.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
@Entity
@Table
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "doctor_id")
	private Integer id;
	@Column
	private String docName;
	@Column
	private String specilization;
	@ManyToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	@JoinTable(
			    name = "doc_patient_table",
			    joinColumns = @JoinColumn(name = "patient_id"),
			    inverseJoinColumns = @JoinColumn(name = "doctor_id")
			
			   )
	private List<Patient> patients = new ArrayList<Patient>();
	
	public Doctor() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Doctor(String docName, String specilization) {
		super();
		this.docName = docName;
		this.specilization = specilization;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDocName() {
		return docName;
	}

	public void setDocName(String docName) {
		this.docName = docName;
	}

	public String getSpecilization() {
		return specilization;
	}

	public void setSpecilization(String specilization) {
		this.specilization = specilization;
	}

	public List<Patient> getPatients() {
		return patients;
	}

	public void setPatients(List<Patient> patients) {
		this.patients = patients;
	}

	@Override
	public String toString() {
		return "Doctor [id=" + id + ", docName=" + docName + ", specilization=" + specilization + ", patients="
				+ patients + "]";
	}
	
	

}
