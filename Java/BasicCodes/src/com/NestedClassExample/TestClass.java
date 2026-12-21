package com.NestedClassExample;

public class TestClass {

	public static void main(String[] args) {
		
		Supervillain sv = new Supervillain() {
				public void villainName(String name) 
				{
					System.out.println("Welcome Super Villain -  "+name);
				}		
		};
	sv.villainName("Gabbar");
	
	Supervillain sv2 = new Supervillain() {
		public void villainName(String name)
		{
			System.out.println("Welcome Super villain - "+name);
		}
	};
	sv.villainName("Loki");
	
	
	}

}
