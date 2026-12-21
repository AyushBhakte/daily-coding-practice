package com.functionalinterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class EmployeeBonus {

	public static void main(String[] args) {
		List<Employee> employees = new ArrayList<>();
		
		employees.add(new Employee(101,"Ayush",4500,4.5));
		employees.add(new Employee(102,"Alpesh",70000,4.5));
		employees.add(new Employee(103,"Sarang",30000,4.5));
		employees.add(new Employee(104,"Chandan",40000,4.5));
		employees.add(new Employee(105,"Akshay",45000,4.5));
		
		Predicate<Employee> isHigherPerformer = employee -> employee.getRating() >=4;
		Function<Employee,Double> bonus = employee-> employee.getSalary() * 1.10;
	
		for(Employee employee : employees)
		{
			if(isHigherPerformer.test(employee))
			{
				Double incresedSalary = bonus.apply((Employee) employee);
				System.out.println("Name : "+employee.getName()
				+" Rating "+ employee.getRating()
				+" Bonus : "+ incresedSalary);
			}
		}
	}

}
