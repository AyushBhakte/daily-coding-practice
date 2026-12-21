package com.example.entity;

public class JobRequirements 
{
	private Integer id;
	private String designation;
	private Integer salary;
	private String skillsRequired;
	public JobRequirements(Integer id, String designation, Integer salary, String skillsRequired) {
		super();
		this.id = id;
		this.designation = designation;
		this.salary = salary;
		this.skillsRequired = skillsRequired;
	}
	
	public JobRequirements() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public String toString() {
		return "JobRequirements [id=" + id + ", designation=" + designation + ", salary=" + salary + ", skillsRequired="
				+ skillsRequired + "]";
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public Integer getSalary() {
		return salary;
	}
	public void setSalary(Integer salary) {
		this.salary = salary;
	}
	public String getSkillsRequired() {
		return skillsRequired;
	}
	public void setSkillsRequired(String skillsRequired) {
		this.skillsRequired = skillsRequired;
	}
	
	
}
