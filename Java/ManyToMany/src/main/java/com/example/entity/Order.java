package com.example.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_table")
public class Order {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "order_id")
	private Integer id;
	@Column(name = "customer_name")
	private String cutomerName;
	@Column(name = "date")
	private LocalDate date;
	@Column(name = "address")
	private String address;
	
	@ManyToMany(
//			fetch = FetchType.LAZY,
			fetch = FetchType.EAGER,
			mappedBy = "orders")
	private List<Product> products = new ArrayList<Product>();

	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Order(String cutomerName, LocalDate date, String address) {
		super();
		this.cutomerName = cutomerName;
		this.date = date;
		this.address = address;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCutomerName() {
		return cutomerName;
	}

	public void setCutomerName(String cutomerName) {
		this.cutomerName = cutomerName;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	@Override
	public String toString() {
	    return "Order [id=" + id + ", cutomerName=" + cutomerName + ", date=" + date + ", address=" + address + "]";
	}
	
}
