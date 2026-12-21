package com.filter_unique_product_tags;

import java.util.Objects;

public class Gadget 
{
	
	private Integer serialNumber;
	private String modelName;
	private double price;
	public Integer getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(Integer serialNumber) {
		this.serialNumber = serialNumber;
	}
	public String getModelName() {
		return modelName;
	}
	public void setModelName(String modelName) {
		this.modelName = modelName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public Gadget(Integer serialNumber, String modelName, double price) {
		super();
		this.serialNumber = serialNumber;
		this.modelName = modelName;
		this.price = price;
	}
	@Override
	public int hashCode() {
		return Objects.hash(serialNumber);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Gadget other = (Gadget) obj;
		return Objects.equals(serialNumber, other.serialNumber);
	}
	

}
