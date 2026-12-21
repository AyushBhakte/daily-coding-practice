package com.list.arraylist;

import java.util.ArrayList;

public class ArrayList3 
{

	public static void main(String[] args) 
	{
		
		ArrayList<Student>al = new ArrayList<>();
		al.add(new Student(1,"John","John@gmail.com","male"));
		al.add(new Student(2,"Tony","Tony@gmail.com","male"));
		al.add(new Student(3,"Rony","Rony@gmail.com","male"));
		al.add(new Student(4,"Danny","Danny@gmail.com","female"));
		al.add(new Student(5,"Elizabeth","Elizabeth@gmail.com","female"));
	
		for(Student std : al)
		{
			if(std.getGender().equalsIgnoreCase("male"))
			{
			System.out.print(std.getName()+" "+std.getEmail()+" "
		+std.getGender());
			System.out.println();
			}	
		}
	}
}
