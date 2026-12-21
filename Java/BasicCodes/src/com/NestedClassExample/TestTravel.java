package com.NestedClassExample;

public class TestTravel {

	public static void main(String[] args) {
		TravelMode tm = new TravelMode() {
			public void transport(String mode) 
			{
			System.out.println("Travel mode -  "+mode);
			}		
			
			public int ticket_price(String from,String to)
			{
				System.out.println("Departure : "+from);
				System.out.println("Arrival : "+to);
				return 1450; 
			}
			
	};
			tm.transport("Train");
			tm.ticket_price("Pune", "Goa");
			//System.out.println(f);
	}

}
