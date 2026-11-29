package com.app.dao;

import java.sql.*;

public class DBConnection {
      
	
	public static Connection getConnection() {
		String url = "jdbc:mysql://localhost:3306/foodapp";
		String name = "root";
		String password = "root";
		Connection connection = null ;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url,name,password);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return connection;
	}
}
