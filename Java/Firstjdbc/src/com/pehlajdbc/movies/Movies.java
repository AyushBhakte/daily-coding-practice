package com.pehlajdbc.movies;

public class Movies {
private int id;
private String name;
private int realeaseYear;
private String heroName;
private String heroineName;
public Movies(int id, String name, int realeaseYear, String heroName, String heroineName) {
	super();
	this.id = id;
	this.name = name;
	this.realeaseYear = realeaseYear;
	this.heroName = heroName;
	this.heroineName = heroineName;
}

//no argument constructor for scanner class
public Movies() {

}

public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getRealeaseYear() {
	return realeaseYear;
}
public void setRealeaseYear(int realeaseYear) {
	this.realeaseYear = realeaseYear;
}
public String getHeroName() {
	return heroName;
}
public void setHeroName(String heroName) {
	this.heroName = heroName;
}
public String getHeroineName() {
	return heroineName;
}
public void setHeroineName(String heroineName) {
	this.heroineName = heroineName;
}


}
