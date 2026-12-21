package com.dateandtime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Example1 {

	public static void main(String[] args) {
		
		LocalDate today = LocalDate.now();//current date
		LocalTime currentTime = LocalTime.now();// currentTime
		LocalDateTime currentDayTime = LocalDateTime.now();//currentDayTime
		
		System.out.println(today);
		System.out.println(currentTime);
		System.out.println(currentDayTime);
		
		LocalDate independenceDay = LocalDate.of(1947, 8, 15);
		System.out.println(independenceDay);
		
		System.out.println("Year :- " + today.getYear());
		System.out.println("Month :- " +today.getMonth());
		System.out.println("Day :- " +today.getDayOfMonth());
		
		System.out.println("Month :- " +today.getDayOfWeek());
		
		
		
		
	}

}
