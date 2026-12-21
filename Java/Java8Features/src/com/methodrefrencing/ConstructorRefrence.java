package com.methodrefrencing;

@FunctionalInterface
interface EmployeeCreter{
	Employee create(String name,Double salary);
}

class Employee{
	
	private String name;
	private Double salary;
	
	public Employee(String name,Double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + "]";
	}
}

public class ConstructorRefrence {

	public static void main(String[] args) {
		
		EmployeeCreter createEmployee = Employee::new;
		Employee emp1 = createEmployee.create("Sakshi", 200.20);
		Employee emp2 = createEmployee.create("Anjali", 200.20);
		Employee emp3 = createEmployee.create("Sai", 200.20);
		System.out.println(emp1);
		System.out.println(emp2);
	}
}