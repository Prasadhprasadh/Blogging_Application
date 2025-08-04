package com.blog_app.model;

import java.sql.Timestamp;

public class Blog {
	
	private int blogid;
	
	private String blogname;
	
	private String content;
	
	private Timestamp createdat;
	
	private Timestamp updatedat;
	
	private int userid;
	
	private int categoryid;

	public int getBlogid() {
		return blogid;
	}

	public void setBlogid(int blogid) {
		this.blogid = blogid;
	}

	public String getBlogname() {
		return blogname;
	}

	public void setBlogname(String blogname) {
		this.blogname = blogname;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Timestamp getCreatedat() {
		return createdat;
	}

	public void setCreatedat(Timestamp createddate) {
		this.createdat = createddate;
	}

	public Timestamp getUpdatedat() {
		return updatedat;
	}

	public void setUpdatedat(Timestamp updatedat) {
		this.updatedat = updatedat;
	}

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public int getCategoryid() {
		return categoryid;
	}

	public void setCategoryid(int categoryid) {
		this.categoryid = categoryid;
	}
	
	public Blog(String blogname, String content,Timestamp created, Timestamp updated, int userid, int categoryid) {
		this.blogname=blogname;
		this.content=content;
		this.createdat=created;
		updatedat=updated;
		this.userid=userid;
		this.categoryid=categoryid;
	}
	
	public String toString() {
		return "Blog id is "+blogid+" and blog name is "+blogname+" and blog content is "+content+" Created time is "+createdat+
				" Updated time is "+updatedat+" user id is "+userid+" Category id is "+categoryid;
	}
}
