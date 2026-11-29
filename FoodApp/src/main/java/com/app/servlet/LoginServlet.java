package com.app.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

import com.app.dao.UserDAO;
import com.app.model.User;

import javax.servlet.annotation.WebServlet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	        throws ServletException, IOException {

	    String email = req.getParameter("email");
	    String password = req.getParameter("password");

	    UserDAO dao = new UserDAO();
	    User user = dao.loginUser(email, password);

	    if(user != null) {
	        HttpSession session = req.getSession();
	        session.setAttribute("user", user);

	        res.sendRedirect("home.jsp");
	    } else {
	        res.getWriter().println("Invalid Email or Password");
	    }
	}
}