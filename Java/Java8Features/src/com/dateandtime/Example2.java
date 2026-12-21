package com.dateandtime;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class Example2 {

	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		
		LocalDate plusDays = today.plusDays(7);
		LocalDate months = today.minusMonths(2);
		LocalDate plusYears = today.plusYears(3).plusMonths(6);
		
		System.out.println("After 7 days "+ plusDays.getDayOfWeek());
		System.out.println(months.getMonth()+" " + months.getDayOfWeek());
		System.out.println(plusYears);
		
		LocalDate birthDate = LocalDate.of(1980, 05, 03);
		Period age = Period.between(birthDate, today);
		System.out.println(age.getYears()+" "+age.getMonths()+" "+age.getDays());

		LocalTime logic = LocalTime.of(9, 30);
		LocalTime logout = LocalTime.of(19, 00);
		
		Duration shiftTiming = Duration.between(logic, logout);
		System.out.println(shiftTiming.toHours()+" "+(shiftTiming.toMinutes()%60));
	
	}

}
