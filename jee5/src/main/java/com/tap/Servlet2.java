package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Servlet2 extends HttpServlet {
   @Override
protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	   int x1 = Integer.parseInt(req.getParameter("x"));
		int y1 = Integer.parseInt(req.getParameter("y"));
		int product = (x1*y1);
	     int mysum = (int )req.getAttribute("mysum");
		PrintWriter out = resp.getWriter();
		out.println("the sum is "+mysum);
		out.println("the product is "+product);
}
}
