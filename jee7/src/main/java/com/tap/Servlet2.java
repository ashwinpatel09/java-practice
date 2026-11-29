package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Servlet2 extends HttpServlet{

	@Override
protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String name = req.getParameter("username");
		String password = req.getParameter("password");
		
		Cookie[] cookies = req.getCookies();
		
		for(Cookie c : cookies) {
				System.out.println(c.getName()+" "+c.getValue());
		}
		
	   
		
}
}
