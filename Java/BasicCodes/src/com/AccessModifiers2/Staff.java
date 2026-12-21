package com.AccessModifiers2;

import com.AccessModifiers.Admin;
public class Staff extends Admin{

	public static void main(String[] args) {
//		Admin ad = new Admin();
//		ad.admininfo();
		Staff ad = new Staff();
		System.out.println(ad.name);
		ad.admininfo();
	
	}

}
