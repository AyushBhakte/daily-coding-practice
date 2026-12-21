package com.list.arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList2 {

	public static void main(String[] args) {
		
		ArrayList<String> a1 = new ArrayList<>();
		a1.add("Ayush");
		a1.add("Sandesh");
		a1.add("Alpesh");
		a1.add("Mahesh");
		a1.add("Sarang");
		a1.add("Swapnil");
		a1.add("Aryan");
		a1.add("Anjali");
		a1.add("Yuvraj");
		a1.add("Kajal");
		
		
		//1st Approach
//		for(int i=0;i<a1.size();i++)
//		{
//			System.out.println(a1.get(i));
//		}
		
		//2nd Approach
//		for(String str : a1)
//		{
//			System.out.println(str);
//		}
		
		ArrayList al2 = new ArrayList<>();
		al2.add(10001);
		al2.add(true);
		al2.add("5 Star");
		al2.add(20.00);
		al2.add(10.0f);
		al2.add('C');
		
		// for loop
//		for(int i=0; i<al2.size();i++)
//		{
//			System.out.println(al2.get(i));
//		}

//		for(Object obj : al2)
//		{
//			System.out.println(obj);
//		
//			if(obj.equals("5 Star"))
//				{
//			al2.remove(3);
//				}
//		}
		
//		System.out.println(al2);
		
//		Iterator it = al2.listIterator();
//		while(it.hasNext())
//		{
//			if(it.equals("5 Star"))
//			{
//				al2.remove(3);
//				System.out.println("object removed....");
//			}
		
		ArrayList<String> al3 = new ArrayList<>();
		al3.add("Kit Kat");
		al3.add("Dailry Milk");
		al3.add("5 Star");
		System.out.println(al3);
		
		Iterator <String> it = al3.listIterator();
		
		while(it.hasNext())
		{
			
			if("5 Star".equals(it.next()))
			{
				it.remove();
				System.out.println("object removed....");
			}
		
		}
		System.out.println(al3);
	}
}


