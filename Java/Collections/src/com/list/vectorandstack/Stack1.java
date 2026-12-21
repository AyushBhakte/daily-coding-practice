package com.list.vectorandstack;

import java.util.Stack;

public class Stack1 {

	public static void main(String[] args) 
	{
		Stack<String> stack = new Stack<>();
		stack.push("Mango");
		stack.push("Grapes");
		stack.push("Avacado");
		stack.push("Custard Apple");
		
		System.out.println(stack);
		
		System.out.println("Top element of the stack "+stack.peek());
		
		String removedElement = stack.pop();
		System.out.println("Removed Fruit is = "+removedElement);
		System.out.println("Stack after removing elemt = "+stack);
		
		int position = stack.search("Grapes");
		System.out.println("The position of searched element is = "+position);
	
		System.out.println("Checking wheteher the stack is empty = "+stack.empty());
	
	}

}
