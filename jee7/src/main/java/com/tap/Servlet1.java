package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Servlet1 extends HttpServlet{
      @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	String name = req.getParameter("username");
    	String password = req.getParameter("password");
    	
    	
    	Cookie c1 = new Cookie("username",name);
    	Cookie c2 = new Cookie("password",password);
    	
    	resp.addCookie(c1);
    	resp.addCookie(c2);
    	
    	
    	System.out.println("we are in servlet1");
    	    resp.sendRedirect("CallingServlet2");
    	
//       RequestDispatcher rd= req.getRequestDispatcher("CallingServlet2");
//       rd.forward(req, resp);
    }
}
