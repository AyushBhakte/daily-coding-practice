package com.polymorphismExample;

public class MethodOverloading {

	public void display() {
		System.out.println("Empty Display Method!");
	}
	public void display(int zipcode)
	{
		System.out.println("Your Zipcode is : "+zipcode);
	}
	
	public void display(String name ,int age)
	{
		System.out.println(name+" "+age  );
		
	}
	public int display(int a,int b)
	{
		return a+b;
	}
	public void display(String movie,double rating) {
		System.out.println(movie+"-"+rating);
	}
	public String display(String word,boolean bool) {
		StringBuilder sb = new StringBuilder(word);
		sb.reverse();
		if(word.equals(sb.toString()))
		{
			return"Palidrome";
		}
		else {
			return "Not palindrome";
		}
	}
	public static void main(String[] args) {
		MethodOverloading obj=new MethodOverloading();
		obj.display();
		obj.display(732152);
		obj.display("Sidharth",30);
		int sum = obj.display(123, 235);
		System.out.println(sum);
		obj.display("Ghatak", 1.1);
		String result = obj.display("nitin", false);
		System.out.println(result);
	}

}
