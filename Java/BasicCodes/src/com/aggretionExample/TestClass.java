package com.aggretionExample;

public class TestClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Company c1 = new Company(1001,"TCS","Pune");
	Company c2 = new Company(2002,"Amazon","Hyderabad");
	Company c3 = new Company(3003,"Google","Pune");
	
	Employee emp1 = new Employee(11,"Kailash",25,22002.25,c2);
	Employee emp2 = new Employee(22,"Alpesh",25,32002.25,c3);
	Employee emp3 = new Employee(33,"Ayush",25,42002.25,c1);
	
	emp1.display();
	emp2.display();
	emp3.display();
	}

}
