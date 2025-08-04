package com.blog_app.servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.blog_app.DAO.UserDAO;
import com.blog_app.DAOImpl.UserDAOImpl;
import com.blog_app.model.User;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        System.out.println("Email is "+email);
        System.out.println("Password is  "+password);
        UserDAO userDAO = new UserDAOImpl();
        User user = userDAO.getUserByEmail(email);

        System.out.println(user.toString());
        if (user != null) {
            // Set user to session
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            // Redirect to Create Blog page
            resp.sendRedirect("create_blog.jsp");
        } else {
            // Invalid login, redirect to login page with error
        	System.out.println(email+"**********************");
        	System.out.println(password+"&&&&&&&&&&&&&&&&&&&&&&&&&&&");
            resp.sendRedirect("login.html?error=invalid");
        }
    }
}
