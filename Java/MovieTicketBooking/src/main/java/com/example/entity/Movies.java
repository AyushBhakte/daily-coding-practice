package com.example.entity;

import java.util.List;

public class Movies {
	
	private Integer movieId;
	private String movieName;
	private String genre;
	private Double ticketPrice;
	
	private List<Booking> bookings;

	public Movies( String movieName, String genre, Double ticketPrice) {
		super();
	//	this.movieId = movieId;
		this.movieName = movieName;
		this.genre = genre;
		this.ticketPrice = ticketPrice;
		this.bookings = bookings;
	}

	public Movies() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getMovieId() {
		return movieId;
	}

	public void setMovieId(Integer movieId) {
		this.movieId = movieId;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public Double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(Double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

	@Override
	public String toString() {
		return "Movies [movieId=" + movieId + ", movieName=" + movieName + ", genre=" + genre + ", ticketPrice="
				+ ticketPrice + ", bookings=" + bookings + "]";
	}
	
	
}
