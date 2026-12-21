package com.set.hashset;

import java.util.HashSet;

public class HashSet3 {

	public static void main(String[] args)
	{
		HashSet<Movies> movies = new HashSet<>();
		movies.add(new Movies(1,"Dhurandhar","Ranveer Singh","Sara",10));
		movies.add(new Movies(2,"Chava","Vicky Kaushal","Rashmika",10));
		movies.add(new Movies(3,"Devdas","Sharaukh Khan","Aishwarya,Madhuri",10));
		movies.add(new Movies(4,"Sultan","Salman Khan","Anushka",9));
		
		movies.add(new Movies(4,"Multan","Salman Khan","Anushka",9));
		
		for(Movies movie : movies)
		{
			System.out.println(movie.getId()+" "+movie.getName()+" "
				+movie.getActor()+" "+movie.getActoress()+
				" "+movie.getRating());
//			System.out.println(movie);
		}
	}

}
