<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="com.app.model.User" %>

<%
    // Check if user is logged in
    User user = (User) session.getAttribute("user");

    if(user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Welcome, <%= user.getName() %></h2>

<br>

<a href="menu">View Menu</a>

<br><br>

<a href="logout">Logout</a>
</body>
</html>