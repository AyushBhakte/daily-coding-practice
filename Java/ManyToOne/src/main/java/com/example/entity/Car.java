package com.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "car_table")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer id;

    @Column
    private String carName;

    @Column
    private String color;

    @Column
    private double price;

    @Column
    private String fueltype;

    @ManyToOne
    @JoinColumn(name = "brand_id")
    private Brand brand;

    public Car() {
        super();
    }

    public Car(String carName, String color, double price, String fueltype, Brand brand) {
        super();
        this.carName = carName;
        this.color = color;
        this.price = price;
        this.fueltype = fueltype;
        this.brand = brand;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getFueltype() {
        return fueltype;
    }

    public void setFueltype(String fueltype) {
        this.fueltype = fueltype;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "Car [id=" + id + ", carName=" + carName + ", color=" + color + ", price=" + price
                + ", fueltype=" + fueltype + ", brand=" + brand + "]";
    }
}