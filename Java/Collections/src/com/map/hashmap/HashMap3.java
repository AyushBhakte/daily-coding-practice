package com.map.hashmap;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMap3 {

	public static void main(String[] args)
	{
		
	  HashMap<Student,Integer>students = new HashMap<>();
	  students.put(new Student(101, "Sagar","Fullstack Java"),90);
	  students.put(new Student(102, "Ayush","Data Science"),95);
	  students.put(new Student(101, "Ritesh","Data Analytics"),95);
	  students.put(new Student(104, "Vedant","Automation Testing"),85);
	  students.put(new Student(105, "Alpesh","Manual Testing"),85);
	  
	  Set<Entry<Student,Integer>>set = students.entrySet();
	  for(Entry<Student,Integer>stud : set)
	  {
		System.out.println(stud.getKey().getRollNo()+"-> "+stud.getValue());
	  }
	}
}