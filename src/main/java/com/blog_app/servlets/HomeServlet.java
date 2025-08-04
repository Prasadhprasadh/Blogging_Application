package com.blog_app.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.blog_app.DAO.BlogDAO;
import com.blog_app.DAOImpl.BlogDAOImpl;
import com.blog_app.model.Blog;

@WebServlet("/home")
public class HomeServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
			//HttpSession session=req.getSession();
		BlogDAO blogDAOImpl = new BlogDAOImpl();
		List<Blog> allBlogDetails = blogDAOImpl.getAllBlogDetails();
		
	//	session.setAttribute("allblogdetails", allBlogDetails);
		
		//resp.sendRedirect("home.jsp");
		req.setAttribute("allblogs", allBlogDetails);
		req.getRequestDispatcher("/home.jsp").include(req, resp);
	}
}
