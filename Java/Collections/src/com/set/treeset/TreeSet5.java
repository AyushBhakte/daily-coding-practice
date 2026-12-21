package com.set.treeset;

import java.util.TreeSet;

public class TreeSet5 {

	public static void main(String[] args)
	{
		TreeSet<TouristPlaces> places = new TreeSet<>(new PlaceComparator());
		places.add(new TouristPlaces(1,"Shinhagad","Pitla Bhakri"));
		places.add(new TouristPlaces(2,"Lohagad","Scenary"));
		places.add(new TouristPlaces(4,"Shaniwar Wada","Misal Pav"));
		places.add(new TouristPlaces(3,"Mahabaleshwar","Strawberry"));
		places.add(new TouristPlaces(6,"Shinhagad","Pitla Bhakri"));
		places.add(new TouristPlaces(7,"Lonavala","Chikki"));
		places.add(new TouristPlaces(8,"Tamini Ghat","Devkund Waterfall"));
		places.add(new TouristPlaces(9,"Khadwasla","Bhaji"));
		places.add(new TouristPlaces(10,"Rajiv Gandhi Zoo","Lion"));
		places.add(new TouristPlaces(5,"Andarban Trekk","Trekking"));		
		
		for(TouristPlaces place : places)
		{
			System.out.println(place.getId()+" "+place.getPlace()+" "+place.getSpeciality());
		}
	}

}
