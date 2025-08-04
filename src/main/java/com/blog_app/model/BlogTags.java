package com.blog_app.model;


public class BlogTags {

	//private int blogtagid;
	
	private int blogid;
	
	private int tagid;

//	public int getBlogtagid() {
//		return blogtagid;
//	}
//
//	public void setBlogtagid(int blogtagid) {
//		this.blogtagid = blogtagid;
//	}

	public int getBlogid() {
		return blogid;
	}

	public void setBlogid(int blogid) {
		this.blogid = blogid;
	}

	public int getTagid() {
		return tagid;
	}

	public void setTagid(int tagid) {
		this.tagid = tagid;
	}
	
	public BlogTags(int bid, int tid) {
		blogid=bid;
		tagid=tid;
	}
	
	public String toString() {
		return "The Blog_Tag table and blog id is "+blogid+" and tag id is "+tagid;
	}
}
