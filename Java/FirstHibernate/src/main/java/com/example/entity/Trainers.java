package com.example.entity;

public class Trainers 
{
	private Integer id;
	private String tname;
	private Integer salary;
	private Integer exp;
	private String subject;
	private Integer rating;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTname() {
		return tname;
	}
	public void setTname(String tname) {
		this.tname = tname;
	}
	public Integer getSalary() {
		return salary;
	}
	public void setSalary(Integer salary) {
		this.salary = salary;
	}
	public Integer getExp() {
		return exp;
	}
	public void setExp(Integer exp) {
		this.exp = exp;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "Trainers [id=" + id + ", tname=" + tname + ", salary=" + salary + ", exp=" + exp + ", subject="
				+ subject + ", rating=" + rating + "]";
	}
	
	public Trainers() {
	}
	
	public Trainers(Integer id, String tname, Integer salary, Integer exp, String subject, Integer rating) {
		super();
		this.id = id;
		this.tname = tname;
		this.salary = salary;
		this.exp = exp;
		this.subject = subject;
		this.rating = rating;
	}
		
	
}
