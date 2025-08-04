package com.blog_app.model;


public class Category {
	
	private int categoryid;
	
	private String categoryname;
	
	public int getCategoryid() {
		return categoryid;
	}

	public void setCategoryid(int categoryid) {
		this.categoryid = categoryid;
	}

	public String getCategoryname() {
		return categoryname;
	}

	public void setCategoryname(String categoryname) {
		this.categoryname = categoryname;
	}
	
	public Category(String name) {
		this.categoryname=name;
	}
	
	

	public String toString() {
		return "Category id is "+categoryid+" and category name is "+categoryname;
	}
	
}
