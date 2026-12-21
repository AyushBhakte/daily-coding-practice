package com.list.linkedlist;

public class Product 
{

		private Integer id;
		private String pName;
		private Integer price;
		private String brand;
		public Integer getId() {
			return id;
		}
		public void setId(Integer id) {
			this.id = id;
		}
		public String getpName() {
			return pName;
		}
		public void setpName(String pName) {
			this.pName = pName;
		}
		public Integer getPrice() {
			return price;
		}
		public void setPrice(Integer price) {
			this.price = price;
		}
		public String getBrand() {
			return brand;
		}
		public void setBrand(String brand) {
			this.brand = brand;
		}
		public Product(Integer id, String pName, Integer price, String brand) {
			super();
			this.id = id;
			this.pName = pName;
			this.price = price;
			this.brand = brand;
		}
		
	}


