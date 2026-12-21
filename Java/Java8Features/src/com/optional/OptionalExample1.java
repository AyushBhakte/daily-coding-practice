package com.optional;

import java.util.Optional;

public class OptionalExample1 {

	public static void main(String[] args) {
		String str = "Cyber Success";
//		String str = null; //output :- Optional.empty
		Optional<String> optnl =	Optional.ofNullable(str);
		System.out.println(optnl);
		if(optnl.isPresent()){
			System.out.println(optnl.get()); //if null output will be no value present 
		}
		else {
			System.out.println(optnl.get());
		}
	}

}
