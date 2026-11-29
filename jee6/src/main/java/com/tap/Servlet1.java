package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Servlet1 extends HttpServlet{
	int count = 3 ;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        String orgPassword = "dj2026";
	        String userPassword = req.getParameter("password");
	        resp.setContentType("text/html");
	        PrintWriter out = resp.getWriter();
	        
	        if(orgPassword.equals(userPassword)) {
	        	out.println("WELCOME TO HOMEPAGE");
	        }
	        else if(count>=1) {
	        	out.println("Invalid password "+count+" attempt left");
	        	count--;
	        	RequestDispatcher rd =req.getRequestDispatcher("index.html");
	        	rd.include(req, resp);
	        }
	        else {
	        	out.println("Attempt over , please meet admin");
	        }
	        
	}
	

}
