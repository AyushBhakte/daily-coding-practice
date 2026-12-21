package com.NestedClassExample;

public class MainClass {

	public static void main(String[] args) {
		//accessing method of member inner class
		
//		Pizza p = new Pizza();
//		Pizza.Farmhouse obj = p.new Farmhouse();
//		
//		obj.bake();
		
	//accession static method of static inner class 
	//	Biryani.Ingredients.cook();if static we can directly call 
	//if not static then we need to create a obj and then call 
	Biryani .Ingredients ing = new Biryani.Ingredients();
	ing.cook();
	}

}
