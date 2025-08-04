package com.blog_app.DAO;

import java.util.List;

import com.blog_app.model.User;

public interface UserDAO {

	boolean addUserDetails(User user);
	
	void updateUserDetails(User user);
	
	void deleteUserDetails();
	
	User getUserByEmail(String email);
	
	List<User> getAllUsers();
	
	//User getUserByEmail(String email);
}
