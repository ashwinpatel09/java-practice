package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Servlet1 extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int x1 = Integer.parseInt(req.getParameter("x"));
		int y1 = Integer.parseInt(req.getParameter("y"));
		int sum = (x1+y1);
		req.setAttribute("mysum", sum);
//		PrintWriter out = resp.getWriter();
//		out.println("the sum is "+sum);
		
		RequestDispatcher rd = req.getRequestDispatcher("CallingServlet2");
		rd.include(req,resp);
	}

}
