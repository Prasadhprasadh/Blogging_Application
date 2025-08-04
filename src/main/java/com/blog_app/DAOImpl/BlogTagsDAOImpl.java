package com.blog_app.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.blog.utility.ConnectionUtility;
import com.blog_app.DAO.BlogTagsDAO;
import com.blog_app.model.BlogTags;

public class BlogTagsDAOImpl extends ConnectionUtility implements BlogTagsDAO{

	static final String insert="insert into blog_tags (blogid, tagid) values (? ,?)"; 
	//static final String update="update blog_tags set blogid= ?, tagid= ? where id = ?";
	static final String delete="delete from blog_tags where blogid= ? AND tagid= ?";
	static final String getblogtagbybyid="select * from blog_tags where blogid= ? AND tagid= ?";
	static final String getAllblogtags="select * from blog_tags";
	
	public void addblogtag(BlogTags blogtags) {
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(insert);
			pstmt.setInt(1, blogtags.getBlogid());
			pstmt.setInt(2, blogtags.getTagid());
			
			int val = pstmt.executeUpdate();
			System.out.println("Successfully inserted "+val);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

//	@Override
//	public void updateblogtag(BlogTags blogtags) {
//		Connection connection = requestConnection();
//		try {
//			PreparedStatement pstmt = connection.prepareStatement(update);
//			pstmt.setInt(1, blogtags.getBlogid());
//			pstmt.setInt(2, blogtags.getTagid());
//			pstmt.setInt(3, blogtags.getBlogtagid());
//			
//			int val = pstmt.executeUpdate();
//			System.out.println("Successfully updated "+val);
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}		
//	}

	@Override
	public void deleteblogtag(BlogTags blogtags) {
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(delete);
			pstmt.setInt(1, blogtags.getBlogid());
			pstmt.setInt(2, blogtags.getTagid());
			
			int val = pstmt.executeUpdate();
			System.out.println("Successfully deleted "+val);
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	@Override
	public BlogTags getblogtag(BlogTags blogtags) {
		BlogTags blogtag=null;
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(getblogtagbybyid);
			pstmt.setInt(1, blogtags.getBlogid());
			pstmt.setInt(2, blogtags.getTagid());
			
			ResultSet res = pstmt.executeQuery();
			if(res.next()) {
				System.out.println("result set ");
				int blogid=res.getInt("blogid");
				int tagid=res.getInt("tagid");
				
				blogtag = new BlogTags(blogid, tagid);

			}
			System.out.println("Successfully fetched  "+blogtag.toString());
		} catch (SQLException e) {
			e.printStackTrace();
		}		return blogtag;
	}

	@Override
	public List<BlogTags> getallblogtags() {
		List<BlogTags> allblogtag=new ArrayList<>();
		Connection connection = requestConnection();
		try {
			PreparedStatement pstmt = connection.prepareStatement(getAllblogtags);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				int blogid=res.getInt("blogid");
				int tagid=res.getInt("tagid");
				
				BlogTags blogtag = new BlogTags(blogid, tagid);
				//blogtag.setBlogtagid(res.getInt("id"));
				allblogtag.add(blogtag);
				
				System.out.println("Successfully fetched  "+blogtag.toString());
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return allblogtag;
	}

}
