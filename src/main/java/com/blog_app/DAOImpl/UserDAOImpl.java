package com.blog_app.DAOImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.blog_app.DAO.UserDAO;
import com.blog_app.model.User;

public class UserDAOImpl implements UserDAO{

	static final String add_query=" insert into user (name, emailid , password, phone) values ( ? ,?, ?, ?)";
	static final String email_query="select * from user where emailid= ? ";
	//static final String emailpassword_query="select * from user where emailid= ?";
	
	static  final String url="jdbc:mysql://localhost:3306/blog_app";
	static final String user1="root";
	static final String password1="king";
	
	@Override
	public boolean addUserDetails(User user) {
		int value=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url, user1, password1);
			PreparedStatement pstmt = con.prepareStatement(add_query);			
			pstmt.setString(1,user.getName());
			pstmt.setString(2, user.getEmail());
			pstmt.setString(3, user.getPassword());
			pstmt.setString(4, user.getPhonenumber());
			System.out.println(user.getName()+"******************");
			value = pstmt.executeUpdate();
			System.out.println(" Rows iserted successfully "+value);
			
			} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
		return value!=0 ? true: false;
	}

	@Override
	public void updateUserDetails(User user) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteUserDetails() {
		// TODO Auto-generated method stub
		
	}

//	@Override
//	public boolean getUserByEmail(String email) {
//		int value=0;
//		
//		try {
//			Connection connection = DriverManager.getConnection(url,user1,password1);
//			PreparedStatement pstmt = connection.prepareStatement(email_query);
//			pstmt.setString(1, email);
//			
//			ResultSet res=pstmt.executeQuery();
//			if(res.next()) {
//				if(res.getInt(1)>0) {
//					System.out.println("Email already Registered ");
//					value=1;
//				}
//				else {
//					System.out.println("Email not yet registered ");
//				}
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		
//		return value == 0 ? false : true;
//	}

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User getUserByEmail(String email) {
			User user=null;
		try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url,user1,password1);
			PreparedStatement pstmt = connection.prepareStatement(email_query);
			pstmt.setString(1, email);
			//pstmt.setString(2, password);
			
			ResultSet res = pstmt.executeQuery();
			if(res.next()) {
				int userid=res.getInt("userid");
				String name=res.getString("name");
				String email1=res.getString("emailid");
				String password1=res.getString("password");
				String phone=res.getString("phone");
				
				user = new User(name, email1, password1, phone);
				user.setUserid(userid);
				System.out.println(user+"**************************************");
			}
			
		}
		catch(SQLException | ClassNotFoundException e) {
			
		}
			
		return user;
	}

}
