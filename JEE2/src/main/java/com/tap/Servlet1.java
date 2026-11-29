package com.tap;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Servlet1 extends HttpServlet{
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	String url = "jdbc:mysql://localhost:3306/jee";
    	String username = "root";
    	String passw="root";
    	String query="INSERT INTO employee(name,email,password,phonenumber,address) VALUES(?,?,?,?,?)"; 
    	 PrintWriter out = resp.getWriter();
    	
    	String name = req.getParameter("name");
    	String email = req.getParameter("email");
    	String password = req.getParameter("password");
    	String phonenumber = req.getParameter("phonenumber");
    	String address = req.getParameter("address");
    	
           try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url,username,passw);
	         PreparedStatement stmt = connection.prepareStatement(query);
	         
	         stmt.setString(1, name);
	         stmt.setString(2, email);
	         stmt.setString(3, password);
	         stmt.setString(4, phonenumber);
	         stmt.setString(5, address);
	         int n = stmt.executeUpdate();
	         
	         
	         if(n == 1) {
	        	 out.println("registerr successful");
	        	 System.out.println("register success");
	        	 }
	         
		} catch (Exception e) {
			out.println("registerr Unsuccessful");
			e.printStackTrace();
		}
    	
    	
    }
}
