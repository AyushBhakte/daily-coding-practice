package com.example;

public class Festivals {

    private int id;
    private String name;
    private String description;
    private String month;
    private String sweets;

    // Default constructor
    public Festivals() {
        super();
    }

    // Parameterized constructor
    public Festivals(String name, String description, String month, String sweets) {
        super();
        this.name = name;
        this.description = description;
        this.month = month;
        this.sweets = sweets;
    }

    // Getter and Setter for id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Getter and Setter for month
    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    // Getter and Setter for sweets
    public String getSweets() {
        return sweets;
    }

    public void setSweets(String sweets) {
        this.sweets = sweets;
    }

    @Override
    public String toString() {
        return "Festivals [id=" + id
                + ", name=" + name
                + ", description=" + description
                + ", month=" + month
                + ", sweets=" + sweets + "]";
    }
}