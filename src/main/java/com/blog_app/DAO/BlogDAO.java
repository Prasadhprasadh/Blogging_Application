package com.blog_app.DAO;

import java.util.List;

import com.blog_app.model.Blog;
import com.blog_app.model.BlogTags;

public interface BlogDAO {

	default void addBlog(Blog blog) {
	}
	
	void updateBlog(Blog blog);
	
	void deleteBlog(int blogid);
	
	Blog getBlogDetails(int blogid);
	
	List<Blog> getAllBlogDetails();
}
