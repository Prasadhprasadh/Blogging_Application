<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
   <%@ page import="java.util.*,com.blog_app.model.Blog,com.blog_app.model.User "%>
    
<%@ page import="javax.servlet.http.HttpSession" %>
<%
    HttpSession session1 = request.getSession(false);
    String userEmail = (session1 != null) ? (String) session1.getAttribute("email") : null;
%>

<!DOCTYPE html>
<html>
<head>
    <title>All Blogs</title>
</head>
<body>

<h1>All Blogs</h1>

<!-- Conditionally show Create Blog and My Blogs buttons -->
<% if (userEmail != null) { %>
    <a href="create_blog.jsp"><button>Create Blog</button></a>
    <a href="MyBlogsServlet"><button>My Blogs</button></a>
<% } else { %>
    <a href="login.html"><button>Login to Create Blog</button></a>
<% } %>

<!-- Search bar -->
<form action="SearchServlet" method="get">
    <input type="text" name="query" placeholder="Search by title or tag">
    <input type="submit" value="Search">
</form>

<!-- Blogs list -->
<%-- Loop through blog list (fetched in HomeServlet) and show all blogs --%>
<% 
    List<Blog> blogs = (List<Blog>) request.getAttribute("allblogs");
    for (Blog blog : blogs) {
%>
    <div style="border:1px solid gray; padding:10px; margin:10px;">
        <h3><%= blog.getBlogname() %></h3>
        <p><%= blog.getContent() %></p>
        <small>Created at : <%= blog.getCreatedat() %></small>
    </div>
<% } %>

</body>
</html>
    