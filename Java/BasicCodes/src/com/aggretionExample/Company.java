package com.aggretionExample;

public class Company {
int cid;
String cname;
String caddress;
public Company(int cid, String cname, String caddress) {
	super();
	this.cid = cid;
	this.cname = cname;
	this.caddress = caddress;
}
public void companyData() {
	System.out.println(cid+" - "+cname+" - "+caddress );
	
}
}
