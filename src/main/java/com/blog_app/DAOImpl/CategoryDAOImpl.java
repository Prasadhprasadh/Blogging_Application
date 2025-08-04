package com.blog_app.DAOImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.blog_app.DAO.CategoryDAO;
import com.blog_app.model.Category;

public class CategoryDAOImpl implements CategoryDAO{

	//static final String insert_query="select * from category where id=\"\" OR 1=1";  //sql inject query
	//String input="\"\" OR 1=1";
	static final String insert="insert into category (name) values = ?";
	static final String get_query="select * from category where id= ?";
	static final String update_query="update category set name = ? where id = ?";
	static final String delete_query="delete from category where id= ?";
	static final String get_alldetails="select * from category";
	
	static final String get_idbyname="select * from category where name= ?";
	
	static final String url="jdbc:mysql://localhost:3306/blog_app";

	static final String name="root";
	static final String password="king";
	
	@Override
	public void addCategory(String category) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded ");
			Connection connection = DriverManager.getConnection(url,name,password); 
			System.out.println("Connection established ");
			
			 PreparedStatement pstmt = connection.prepareStatement(insert);
			//Statement statement = connection.createStatement();
			//pstmt.setString(1, input);
//			ResultSet res = pstmt.executeQuery();
//			System.out.println(res.toString());
//			while(res.next()) {
//				System.out.println(res.getInt(1));
//			}
			 
			 pstmt.setString(1, category);
			 int val = pstmt.executeUpdate();
			 System.out.println(" Rows inserted Successfully "+val);
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

		
	}

	@Override
	public Category getCategory(int cid) {
		Category category = null;
		try {
			Connection connection = DriverManager.getConnection(url,name, password);
			System.out.println("Connection established ");
			PreparedStatement pstmt = connection.prepareStatement(get_query);
			System.out.println("Valued added to prepared statement ");
			pstmt.setInt(1,cid);
			
			ResultSet res = pstmt.executeQuery();
			boolean kk=false;
			while(kk=res.next()) {
				System.out.println(kk);
				System.out.println("Category id is "+res.getInt(1)+" Category is "+res.getString(2));
				String categoryname=res.getString("name");
				category =new Category(categoryname);
				category.setCategoryid(res.getInt("id"));
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return category;
	}

	public Category getCategoryIdByName(String name) {
		Category category = null;
		try {
			Connection connection = DriverManager.getConnection(url,name, password);
			System.out.println("Connection established ");
			PreparedStatement pstmt = connection.prepareStatement(get_query);
			System.out.println("Valued added to prepared statement ");
			pstmt.setString(1,name);
			
			ResultSet res = pstmt.executeQuery();
			boolean kk=false;
			while(kk=res.next()) {
				System.out.println(kk);
				System.out.println("Category id is "+res.getInt(1)+" Category is "+res.getString(2));
				String categoryname=res.getString("name");
				category =new Category(categoryname);
				category.setCategoryid(res.getInt("id"));
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return category;
	}

	
	
	@Override
	public List<Category> getAllCategories() {
		List<Category> allcategories=new ArrayList<>();
		
		try {
			Connection connection = DriverManager.getConnection(url,name, password);
			PreparedStatement pstmt = connection.prepareStatement(get_alldetails);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				String categoryname=res.getString(2);
				Category category = new Category(categoryname);
				category.setCategoryid(res.getInt(1));
				
				allcategories.add(category);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return allcategories;
	}

	@Override
	public void updateCategory(Category category) {
		try {
			Connection connection = DriverManager.getConnection(url,name, password);
			PreparedStatement pstmt = connection.prepareStatement(update_query);
			
			pstmt.setString(1, category.getCategoryname());
			pstmt.setInt(2, category.getCategoryid());
			
			int val = pstmt.executeUpdate();
			System.out.println(" Rows updated Successfully "+val);
		}
		catch(SQLException e) {
			
		}
		
	}

	
	public void deleteCategory(int cid) {
		try {
			Connection connection = DriverManager.getConnection(url,name,password);
			PreparedStatement pstmt = connection.prepareStatement(delete_query);
			pstmt.setInt(1, cid);
			
			int val = pstmt.executeUpdate();
			System.out.println("Rows deleted Successfully "+val);
		}
		catch(SQLException e){
			e.printStackTrace();
		}
		
	}



}
