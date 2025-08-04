package com.blog_app.servlets;

import java.io.IOException;
import java.sql.Timestamp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.blog_app.DAOImpl.BlogDAOImpl;
import com.blog_app.DAOImpl.CategoryDAOImpl;
import com.blog_app.model.Blog;
import com.blog_app.model.Category;
import com.blog_app.model.User;

@WebServlet("/create_blog")
public class CreateBlogServlet extends HttpServlet  {

	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String blogname=req.getParameter("blogname");
		String content=req.getParameter("content");
		String tags=req.getParameter("tags");
		String categoryname=req.getParameter("category");
		
		HttpSession session = req.getSession();
		User user=(User) session.getAttribute("user");
		
		CategoryDAOImpl categoryDAOImpl = new CategoryDAOImpl();
		Category category = categoryDAOImpl.getCategoryIdByName(categoryname);
		
		Blog blog = new Blog(blogname, content, new Timestamp(System.currentTimeMillis()), new Timestamp(System.currentTimeMillis()), user.getUserid(), category.getCategoryid());
		
		BlogDAOImpl blogDAOImpl = new BlogDAOImpl();
		blogDAOImpl.addBlog(blog);
		
		resp.sendRedirect("HomeServlet");
	}
	
}
