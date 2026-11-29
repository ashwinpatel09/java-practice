package DaoImplementation;

import model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import dao.Dao;

public class DaoImpl implements Dao{
	String url = "jdbc:mysql://localhost:3306/dao";
	  String username = "root";
	  String password = "root";
	  Connection connection = null;
	  String insert = "INSERT INTO `employee`(`id`,`name`,`email`,`department`,`salary`) VALUES(?,?,?,?,?)";
	  String select_one = "SELECT * FROM `employee` WHERE `id`=?";
	  String select = "SELECT * FROM `employee`";
	
	public DaoImpl(){
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
   	 connection = DriverManager.getConnection(url,username,password);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
      public void addEmployee(Employee emp) {
    	  PreparedStatement statement = null;
    	  try {
    	 statement = connection.prepareStatement(insert);
    	 statement.setInt(1,emp.getId());
    	 statement.setString(2,emp.getName());
    	 statement.setString(3,emp.getEmail());
    	 statement.setString(4,emp.getDepartment());
    	 statement.setInt(5,emp.getSalary());
    	 System.out.println(statement.executeUpdate());
    	  }
    	  catch(Exception e) {
    		  e.printStackTrace();
    	  }
      }
      
      public Employee getEmployee(int id) {
    	  Employee e = null;
    	  try {
           PreparedStatement statement = connection.prepareStatement(select_one);
           statement.setInt(1, id);
    	  ResultSet rs = statement.executeQuery();
    	      
    	      if(rs.next()) {
    	     int id1 = rs.getInt("id");
    	     String name=rs.getString("name");
    	     String email=rs.getString("email");
    	     String department=rs.getString("department");
    	     int salary=rs.getInt("salary");
    	     
    	      e = new Employee(id1,name,email,department,salary);
    	      }
    	  }
    	  catch(Exception exc) {
    		  exc.printStackTrace();
    	  }
    	  return e;
      }
      
      public List<Employee> getAll(){
    	  Employee e = null;
    	  List<Employee> al = new ArrayList();
    	  try {
			Statement statement = connection.createStatement();
			ResultSet rs = statement.executeQuery(select);
			
			while(rs.next()) {
				int id1 = rs.getInt("id");
	    	     String name=rs.getString("name");
	    	     String email=rs.getString("email");
	    	     String department=rs.getString("department");
	    	     int salary=rs.getInt("salary");
	    	     e = new Employee(id1,name,email,department,salary);
	    	     al.add(e);
			}
		  } 
    	  catch (Exception exc) {
			exc.printStackTrace();
		  }
    	  return al;
      }
      
      
      
      
      
      
      
}
