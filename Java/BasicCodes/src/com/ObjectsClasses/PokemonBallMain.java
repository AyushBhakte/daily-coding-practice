package com.ObjectsClasses;

public class PokemonBallMain {

	public static void main(String[] args) {
		
		Pokemon poki1 = new Pokemon(101,"Pikachu","Electric");
		Pokemon poki2 = new Pokemon(202,"Charizard","Fire");
		Pokemon poki3 = new Pokemon();
		poki3.setId(303);
		poki3.setName("Bulbasaur");
		poki3.setType("Grass");
		
		Pokemon poki4=new Pokemon();
		poki4.setId(404);
		poki4.setName("Squirtel");
		poki4.setType("Water");

	System.out.println(poki3);
	System.out.println(poki2);
	System.out.println(poki1);
	System.out.println(poki4);
	
	System.out.println(poki3.getClass());//gives class information
	System.out.println(poki3.hashCode());//give class hash code
	
	
	
	
	}

}
