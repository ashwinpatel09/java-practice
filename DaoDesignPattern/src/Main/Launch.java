package Main;

import java.util.List;
import java.util.Scanner;
import DaoImplementation.DaoImpl;
import model.Employee;

public class Launch {

	public static void main(String[] args) {
//		Employee emp = new Employee();
		Scanner scan = new Scanner(System.in);
		
//		System.out.println("enter the id");
//		emp.setId(scan.nextInt());
//		System.out.println("enter the name");
//		emp.setName(scan.next());
//		System.out.println("enter the email");
//		emp.setEmail(scan.next());
//		System.out.println("enter the department");
//		emp.setDepartment(scan.next());
//		System.out.println("enter the salary");
//		emp.setSalary(scan.nextInt());
		
		DaoImpl d = new DaoImpl();
		List<Employee> emp = d.getAll();
		
		for(Employee e:emp) {
			System.out.println(e);
		}
	}

}
