package com.app.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import com.app.dao.UserDAO;
import com.app.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
		
	 protected void doPost(HttpServletRequest req, HttpServletResponse res)
	            throws ServletException, IOException {

	        String name = req.getParameter("name");
	        String email = req.getParameter("email");
	        String password = req.getParameter("password");

	        User user = new User();
	        user.setName(name);
	        user.setEmail(email);
	        user.setPassword(password);

	        UserDAO dao = new UserDAO();

	        if(dao.registerUser(user)) {
	            res.sendRedirect("login.jsp");
	        } else {
	            res.getWriter().println("Registration Failed");
	        }
}
}