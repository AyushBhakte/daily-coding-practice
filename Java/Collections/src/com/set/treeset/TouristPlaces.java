package com.set.treeset;

public class TouristPlaces 
{
	private Integer id;
	private String place;
	private String speciality;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getPlace() {
		return place;
	}
	public void setPlace(String place) {
		this.place = place;
	}
	public String getSpeciality() {
		return speciality;
	}
	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}
	public TouristPlaces(Integer id, String place, String speciality) {
		super();
		this.id = id;
		this.place = place;
		this.speciality = speciality;
	}
	public TouristPlaces() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
