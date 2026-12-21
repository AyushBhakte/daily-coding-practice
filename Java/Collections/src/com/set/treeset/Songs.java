package com.set.treeset;

public class Songs implements Comparable<Songs>  
{
	private Integer id;
	private String sname;
	private String singer;
	public Songs(Integer id, String sname, String singer) {
		super();
		this.id = id;
		this.sname = sname;
		this.singer = singer;
	}
	public Songs() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSinger() {
		return singer;
	}
	public void setSinger(String singer) {
		this.singer = singer;
	}
	@Override
	public int compareTo(Songs o) {
//		if(this.id>o.id)
//		{
//			return 1;
//			
//		}
//		else if(this.id<o.id)
//		{
//			return -1;
//		}
//		else
//		{
//		return 0;
//		}
		
		return this.singer.compareTo(o.singer);
	
	}
}
