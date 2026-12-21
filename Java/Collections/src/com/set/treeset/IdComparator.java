package com.set.treeset;

import java.util.Comparator;

public class IdComparator implements Comparator<TouristPlaces>
{

	@Override
	public int compare(TouristPlaces place1, TouristPlaces place2) 
	{
		if(place1.getId()>place2.getId())
		{
		return 1;
		}
		else if(place1.getId()>place2.getId())
		{
			return -1;
		}
		else
		{
			return 0;
		}
	}
}
