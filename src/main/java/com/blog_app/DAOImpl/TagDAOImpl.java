package com.blog_app.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.blog.utility.ConnectionUtility;
import com.blog_app.DAO.TagDAO;
import com.blog_app.model.Tags;

public class TagDAOImpl extends ConnectionUtility implements TagDAO{
	
	final static String insert="insert into tags (tagname) values ( ? )";
	final static String update="update tags set tagname= ? where tagid= ?";
	static final String delete="delete from tags where tagid= ?";
	static final String gettag="select * from tags where tagid= ?";
	static final String getAlltags="select * from tags";
	
	
	public void addTag(String tagname) {
		
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(insert);
			pstmt.setString(1, tagname);
			
			int val = pstmt.executeUpdate();
			System.out.println("Rows inserted successfully "+tagname);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	public void updateTagname(Tags tags) {
		
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(update);
			pstmt.setString(1, tags.getTagname());
			pstmt.setInt(2, tags.getTagid());
			
			int val = pstmt.executeUpdate();
			System.out.println("Rows updated successfully "+tags.toString());
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void deleteTagname(int tagid) {
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(delete);
			pstmt.setInt(1, tagid);
			
			int val = pstmt.executeUpdate();
			System.out.println("Rows deleted successfully "+tagid);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	
	public Tags getTagname(int tagid) {
		Tags tag=null;
		
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(gettag);
			pstmt.setInt(1, tagid);
			
			ResultSet res = pstmt.executeQuery();
			if(res.next()) {
				String tagname=res.getString("tagname");
				tag=new Tags(tagname);
				tag.setTagid(tagid);
			}
			System.out.println("Rows fetched successfully "+tag.toString());
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return tag;
	}

	public List<Tags> getallTagnames() {
		List<Tags> alltags=new ArrayList<>();
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(getAlltags);
			ResultSet res = pstmt.executeQuery();
			
			while(res.next()) {
				String tagname=res.getString("tagname");
				Tags tag=new Tags(tagname);
				tag.setTagid(res.getInt("tagid"));
				
				alltags.add(tag);
				System.out.println("Rows inserted successfully "+tag.toString());
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return alltags;
	}

}
