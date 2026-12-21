package com.smart_inventory_tracker;

import java.util.ArrayList;
import java.util.Iterator;

import com.list.arraylist.Student;

public class main {

	public static void main(String[] args) {
		ArrayList <Item> li = new ArrayList<>();
		li.add(new Item(1,"Pencil",11));
		li.add(new Item(2,"Eraser",22));
		li.add(new Item(3,"Sharpner",33));
		li.add(new Item(4,"Pen",4));
		li.add(new Item(5,"Scale",55));
	
		//Remove items with stockCount < 10 using Iterator.
		Iterator<Item> itr = li.iterator();
		
		while(itr.hasNext()) 
		{
		Item item = itr.next();
		
		if(item.getStockCount() < 10)
		{
			itr.remove();
		}
		}
		
		//Convert ArrayList to Item.
		Item[] itemArray = li.toArray(new Item[0]);
		
		//Print array elements using standard loop
		System.out.println("Item with Stock >= 10: ");
		for(int i=0;i< itemArray.length;i++)
		{
			System.out.println(
			"Item Id: "+itemArray[i].getItemid()+"Name: "+ itemArray[i].getItemName()+"Stock: "+itemArray[i].getStockCount());
			
		}
		
	}

}
