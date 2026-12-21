package com.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "menu")
public class Menu {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "dish_name",unique = true, length = 30)
	private String dishName;
	
	@Column(name = "dish_price",nullable = false)
	private Double price;
	
	@Column(name = "description")
	private String description;

	public Menu(String dishName, Double price, String description) {
		super();
		this.id = id;
		this.dishName = dishName;
		this.price = price;
		this.description = description;
	}

	public Menu() {	
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDishName() {
		return dishName;
	}

	public void setDishName(String dishName) {
		this.dishName = dishName;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "Menu [id=" + id + ", dishName=" + dishName + ", price=" + price + ", description=" + description + "]";
	}
	
	
}
