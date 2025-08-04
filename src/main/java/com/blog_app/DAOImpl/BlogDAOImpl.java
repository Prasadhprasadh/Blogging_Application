package com.blog_app.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.blog.utility.ConnectionUtility;
import com.blog_app.DAO.BlogDAO;
import com.blog_app.model.Blog;

public class BlogDAOImpl extends ConnectionUtility implements BlogDAO{

	static final String insert="insert into blogs (blogname, content,created_at, updated_at, userid, category_id ) values( ?,?,?,?,?,?)";
	static final String update="update blogs set blogname= ? , content= ?, updated_at= ?, userid= ? , category_id= ? where blogid= ?";
	static final String delete="delete from blogs where blogid= ?";
	static final String getBlogByid="select * from blogs where blogid= ?";
	static final String getallBlogs="select * from blogs";
	
	public  void addBlog(Blog blog) {
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(insert);
			pstmt.setString(1, blog.getBlogname());
			pstmt.setString(2, blog.getContent());
			pstmt.setTimestamp(3,new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(4,new Timestamp(System.currentTimeMillis()));
			pstmt.setInt(5, blog.getUserid());
			pstmt.setInt(6, blog.getCategoryid());
			
			int val = pstmt.executeUpdate();
			System.out.println("Blog inserted Successfully "+val);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	public void updateBlog(Blog blog) {
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(update);
			pstmt.setString(1, blog.getBlogname());
			pstmt.setString(2, blog.getContent());
			//pstmt.setTimestamp(3,new Timestamp(System.currentTimeMillis())); // ignore creaed time 
			pstmt.setTimestamp(3,new Timestamp(System.currentTimeMillis()));   // take updated time only
			pstmt.setInt(4, blog.getUserid());
			pstmt.setInt(5, blog.getCategoryid());
			pstmt.setInt(6, blog.getBlogid());

			
			int val = pstmt.executeUpdate();
			System.out.println("Blog updated Successfully "+val);
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	
	public void deleteBlog(int blogid) {
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(delete);
			pstmt.setInt(1,blogid);
			
			int val = pstmt.executeUpdate();
			System.out.println("Blog deleted Successfully "+val);
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	
	public Blog getBlogDetails(int blogid) {
		Blog blog=null;
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(getBlogByid);
			ResultSet res = pstmt.executeQuery();
			
			String bname=res.getString("blogname");
			String content=res.getString("content");
			Timestamp created=res.getTimestamp("created_at");
			Timestamp updated=res.getTimestamp("updated_at");
			int userid=res.getInt("userid");
			int categoryid=res.getInt("category_id");
			
			blog = new Blog(bname, content, created, updated, userid, categoryid);
			blog.setBlogid(blogid);
			System.out.println("Blog details fetched Successfully "+blog.toString());
			
		} catch (SQLException e) {
			e.printStackTrace();
		}		return blog;
	}

	
	public List<Blog> getAllBlogDetails() {
		List<Blog> allblogs=new ArrayList<>();
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(getallBlogs);
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
			String bname=res.getString("blogname");
			String content=res.getString("content");
			Timestamp created=res.getTimestamp("created_at");
			Timestamp updated=res.getTimestamp("updated_at");
			int userid=res.getInt("userid");
			int categoryid=res.getInt("category_id");
			
			Blog blog = new Blog(bname, content, created, updated, userid, categoryid);
			blog.setBlogid(res.getInt("blogid"));
			allblogs.add(blog);
			
			System.out.println("Blog details fetched Successfully "+blog.toString());
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}		return allblogs;
	}

	
}
