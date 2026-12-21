package com.dateandtime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Example3 {

	public static void main(String[] args) 
	{
		LocalDate now = LocalDate.now();
		System.out.println(now);
		
		DateTimeFormatter format = 
				DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String customDateFormat = now.format(format);
		System.out.println(customDateFormat);
		
		String str = "26/07/2004";
		DateTimeFormatter formatter =
				DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate parseDate = LocalDate.parse(str,formatter);
		System.out.println(parseDate.getYear());
		System.out.println(parseDate.getMonth());
		System.out.println(parseDate.getDayOfWeek());
		
	
	
	}

}
