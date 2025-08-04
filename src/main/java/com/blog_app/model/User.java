package com.blog_app.model;



public class User {

	private int userid;
	
	private String name;

	private String email;
	
	private String password;
	
	private String phonenumber;

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}

	public User(String name,String email, String password, String phonenumber) {
		this.name=name;
		this.email = email;
		this.password = password;
		this.phonenumber = phonenumber;
	}

	@Override
	public String toString() {
		return "User [userid=" + userid + ", email=" + email + ", password=" + password + ", phonenumber=" + phonenumber
				+ "]";
	}
	
	
}
