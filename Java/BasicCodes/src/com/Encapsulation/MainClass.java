package com.Encapsulation;

public class MainClass {

	public static void main(String[] args) {
		Product pro1= new Product();
		
		pro1.setId(101);
		pro1.setName("parle-G");
		pro1.setTagline("G mane genius");
		pro1.setPrice(12);
		
	System.out.println(pro1.getName());
	
	//passing value through constructor
	Product pro2= new Product(202,"thumps Up","Taste the chalenge",101);
	System.out.println(pro2.getTagline());
	
	Product pro3= new Product(203,"Mountain Dew","Dar ke age jeet hai",10);
	System.out.println(pro3.getTagline());
	
	Product pro4= new Product(204,"RedBull","Red bull gives you wings",150);
	System.out.println(pro4.getTagline());
	
	Product pro5= new Product(205,"camppa","give Campa energy",10);
	System.out.println(pro5.getTagline());
	
	Product pro6= new Product(206,"appy","fill the fizz",50);
	System.out.println(pro6.getTagline());
	
	}

//	create a class Book with fields like id,name,author,publisher and create a pojo class for it and create 10 books object 5 using constructor and 5 using setter methods
}