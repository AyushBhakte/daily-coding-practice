package com.streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExample7 {

	public static void main(String[] args) {
		
		 List<Employee> employees = new ArrayList<>();

	        employees.add(new Employee(1,"Rahul", 5000.0));
	        employees.add(new Employee(2,"Ananya", 7000.0));
	        employees.add(new Employee(3,"Rohit", 4500.0));
	        employees.add(new Employee(4,"Priya", 6000.0));
	        employees.add(new Employee(5,"Aman", 5500.0));
		
	        
	        System.out.println("Employees sorted by salary (Descending):");
	        
	       List<Employee> orderEmp =  employees.stream()
	         .sorted(Comparator.comparing(Employee::getSalary).reversed())
	         .collect(Collectors.toList());  
	        
	       for (Employee employees1 : orderEmp) {
	        System.out.println(employees1.getName()+" "+employees1.getSalary());
	}
	        
	       Double salSum =  employees.stream().map(e->e.getSalary())
	    		   .reduce(0.0,(sum,sal)->sum+sal);
	       
	       System.out.println("Sum of Salaries "+ salSum);
	       
	       boolean checkEmpName = employees.stream()
	    		   .anyMatch(s->s.getName().equalsIgnoreCase("ananya"));
	      
	       System.out.println(checkEmpName);
	       
	      Map<Integer,Employee> empMap = employees.stream()
	       .collect(Collectors.toMap(Employee:: getId,employee->employee));
	       Employee employees1 = empMap.get(2);
	       System.out.println("Employee Map Value "+employees1.getName()+" "+employees1.getSalary());
	       
	        
	}

}
