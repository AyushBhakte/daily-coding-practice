package com.ticket_booking_queue;

import java.util.LinkedList;

public class Main {

	public static void main(String[] args) 
	{
		
		//---------------FIFO Queue-------------
		
		LinkedList<Passenger> queue = new LinkedList<>();
		
		queue.add(new Passenger("Ayush",25));
		queue.add(new Passenger("Alpesh",25));
		queue.add(new Passenger("Sarang",25));
		queue.add(new Passenger("Akshay",25));
		
		Passenger ProcessedPassenger = queue.removeFirst();
		
		System.out.println("The Processed Passenger is "+ProcessedPassenger.getPassengerName());

		//---------------LIFO Queue-------------
		
		LinkedList<Passenger> stack = new LinkedList<>();
		stack.push(new Passenger("Divya",24));
		stack.push(new Passenger("Sakshi",24));
		stack.push(new Passenger("Chandan",25));
		
		System.out.println("\nCancellation Order: ");
		
		while(!stack.isEmpty())
		{
			Passenger p = stack.pop();
			System.out.println(p.getPassengerName());
		}
	}

}
