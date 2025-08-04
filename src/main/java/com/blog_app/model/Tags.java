package com.blog_app.model;


public class Tags {

	private int tagid;
	
	private String tagname;

	public int getTagid() {
		return tagid;
	}

	public void setTagid(int tagid) {
		this.tagid = tagid;
	}

	public String getTagname() {
		return tagname;
	}

	public void setTagname(String tagname) {
		this.tagname = tagname;
	}
	
	public Tags(String tagname) {
		this.tagname=tagname;
	}
	
	public String toString() {
		return "Tag id is "+tagid+" and Tag name is "+tagname;
	}
}
