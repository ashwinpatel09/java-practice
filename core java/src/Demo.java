

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

class SortAsc implements Comparator<Employee>{
	
	@Override
	public int compare(Employee o1, Employee o2) {
		Integer id1 = o1.getId() ;
		Integer id2 = o2.getId() ;
		
		return id1.compareTo(id2) ;
	}
}

class SortDsc implements Comparator<Employee>{
	
	@Override
	public int compare(Employee o1, Employee o2) {
		Integer id1 = o1.getId() ;
		Integer id2 = o2.getId() ;
		
		return -1*id1.compareTo(id2) ;
	}
}


class Employee {
	private int id ;
	private String name;
	private String email ;
	
	public Employee(){
		
	}
	
	public Employee(int id , String name , String email){
		this.id = id ;
		this.name = name ;
		this.email = email ;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	@Override
	public String toString() {
		return id+" "+name+" "+email ;
	}
	
	
         
	
}


class Demo{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in) ;
	  
	SortAsc sa = new SortAsc() ;
	SortDsc sd = new SortDsc() ;
	TreeSet<Employee> ts  = null; 
	
	System.out.println("enter the no for ascendin 1 and for descending 2") ;
	int option = scan.nextInt();
	
	if(option == 1) {
		 ts = new TreeSet<Employee>(sa) ;
	}
	else if(option == 2) {
		ts = new TreeSet<Employee>(sd) ;
	}
	else {
		System.out.println ("invalid input") ;
		System.exit(0) ;
	}
		
		
	    System.out.println("enter the number of employee") ;
	    int n = scan.nextInt();
	    scan.nextLine();
	    
	    
	    
	    for(int i=0; i<n ; i++) {
	    		System.out.println("enter the "+i+" details") ;
	    		String details = scan.nextLine();
	    		String[] input = details.split(",") ;
	    		
	    		Employee e = new Employee(Integer.parseInt(input[0]) , input[1] , input[2]);
	    		ts.add(e) ;
	    }
		
	    System.out.println(ts) ;
	    
	    
		
		
	}	
}