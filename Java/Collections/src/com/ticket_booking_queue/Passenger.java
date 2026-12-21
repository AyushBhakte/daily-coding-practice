package com.ticket_booking_queue;

public class Passenger 
	{
		private String passengerName;
		private Integer age;
		public String getPassengerName() {
			return passengerName;
		}
		public void setPassengerName(String passengerName) {
			this.passengerName = passengerName;
		}
		public Integer getAge() {
			return age;
		}
		public void setAge(Integer age) {
			this.age = age;
		}
		public Passenger(String passengerName, Integer age) {
			super();
			this.passengerName = passengerName;
			this.age = age;
		}
		
		
}
