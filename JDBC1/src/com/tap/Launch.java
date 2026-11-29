package com.tap;

import java.io.*;
import java.sql.*;
import java.util.*;

public class Launch {
	static String url = "jdbc:mysql://localhost:3306/jdbc";
	static String username = "root";
	static String password = "root";
	static Connection connection=null;
	static Scanner scan = new Scanner(System.in);
	
    	public static void main(String[] args) {
    		
    		     try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					connection = DriverManager.getConnection(url,username,password);
					PreparedStatement statement =connection.prepareStatement("UPDATE employee SET intro=? WHERE id=?");
					System.out.println("enter the id");
					statement.setInt(2, scan.nextInt());
					FileReader fis= new FileReader("C:\\Users\\patel\\eclipse-workspace\\JDBC1\\text.txt");
					statement.setClob(1, fis);
					int n = statement.executeUpdate();
					System.out.println(n);
				      
				 } catch (Exception e) {
					e.printStackTrace();
				 }
    	
    	    }
		}
	


