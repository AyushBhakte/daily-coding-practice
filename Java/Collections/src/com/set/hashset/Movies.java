package com.set.hashset;

import java.util.Objects;

public class Movies
{
	private Integer id;
	private String name;
	private String actor;
	private String Actoress;
	private Integer rating;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getActor() {
		return actor;
	}
	public void setActor(String actor) {
		this.actor = actor;
	}
	public String getActoress() {
		return Actoress;
	}
	public void setActoress(String actoress) {
		Actoress = actoress;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public Movies(Integer id, String name, String actor, String actoress, Integer rating) {
		super();
		this.id = id;
		this.name = name;
		this.actor = actor;
		Actoress = actoress;
		this.rating = rating;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Movies other = (Movies) obj;
		return Objects.equals(id, other.id);

	}

	
}
