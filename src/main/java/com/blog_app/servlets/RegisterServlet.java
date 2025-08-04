package com.blog_app.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.blog_app.DAO.UserDAO;
import com.blog_app.DAOImpl.UserDAOImpl;
import com.blog_app.model.User;

@WebServlet("/Register")
public class RegisterServlet extends HttpServlet {

	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		
		String name=req.getParameter("name");
		String email=req.getParameter("emailid");
		String password=req.getParameter("password");
		String phone=req.getParameter("phonenumber");
		
		PrintWriter writer = resp.getWriter();
		RequestDispatcher rd;
		
		User user=new User(name,email, password, phone);
		System.out.println(user);
		UserDAO userDAOImpl = new UserDAOImpl();
		if(userDAOImpl.addUserDetails(user)) {
			writer.print(email+ "  Emailid registered Successfully ");
			rd = req.getRequestDispatcher("login.html");
			rd.include(req, resp);
		}
		else {
			writer.print("Email already Exists  ");
			rd = req.getRequestDispatcher("login.html");
			rd.include(req, resp);
		}
	}
	
}
