package com.optional;

import java.lang.classfile.ClassFile.Option;
import java.util.Optional;

public class OptionalExample4 {

	public static void main(String[] args) {
		
		String str = "CHECK";
//		String str = "Welcome to Optional Class";
		
//		Optional<String> opt = Optional.of(str);//java.lang.NullPointerException
//		String str = null; //Default value 
		Optional<String> opt = Optional.ofNullable(str);//CHECK
		String otherString = opt.orElse("Default Value");
		
		System.out.println(otherString);
		
		
		
	}

}
