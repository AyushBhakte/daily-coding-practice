package com.aggretionExample;

public class Employee {
int eid;
String ename;
int eage;
double esalary;
Company comp;//has a relationship (Aggregation)
public Employee(int eid, String ename, int eage, double esalary, Company comp) {

	this.eid = eid;
	this.ename = ename;
	this.eage = eage;
	this.esalary = esalary;
	this.comp = comp;
}

public void display() {
	System.out.println("Employee Details: ");
	System.out.println(eid+" "+ename);
	System.out.println(eage+" - "+esalary);
	comp.companyData();

}
}
