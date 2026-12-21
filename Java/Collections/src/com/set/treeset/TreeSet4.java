package com.set.treeset;

import java.util.TreeSet;

public class TreeSet4 {

	public static void main(String[] args) 
	{
		TreeSet<Songs> songs = new TreeSet<>();
		songs.add(new Songs(1,"Chickni Chameli","Ajay-Atul"));
		songs.add(new Songs(3,"Mitwa","Shankar Mahadevan"));
		songs.add(new Songs(2,"Love Me Ke You","Justein Beiber"));
		
		for(Songs song : songs) {
			System.out.println(song.getId()+" "+song.getSname()+" "+song.getSinger());
		}
		
		
	}

}
