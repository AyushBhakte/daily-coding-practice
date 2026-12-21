package com.pehlajdbc.product;

public class Products {

	private int id;
	private String name;
	private String brand;
	private String tagline;
	
	public Products() {
		
	}

	public Products(int id, String name, String brand, String tagline) {
		super();
		this.id = id;
		this.name = name;
		this.brand = brand;
		this.tagline = tagline;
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

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getTagline() {
		return tagline;
	}

	public void setTagline(String tagline) {
		this.tagline = tagline;
	}
	

}
