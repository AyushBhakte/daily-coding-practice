package com.set.treeset;

import java.util.Comparator;

public class PlaceComparator implements Comparator<TouristPlaces> 
{

	@Override
	public int compare(TouristPlaces place1, TouristPlaces place2) {
		
		return place1.getPlace().compareTo(place2.getPlace());
	
	}

}
