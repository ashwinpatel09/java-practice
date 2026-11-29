package com.tap;

import java.io.File;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JavaToJsonConvertor {
     
	 public static void main(String[] args) throws Exception {
		   
		 Address add = new Address();
		 add.setAuthorName("jorden");
		 add.setAuthorCity("Indore");
		 add.setAge(22);
		 
		 
		 Book b = new Book();
		 b.setId(101);
		 b.setName("dream goal");
		 b.setPrice(500.00);
		 b.setAddress(add);
		 
		 ObjectMapper mapper = new ObjectMapper();
				mapper.writeValue(new File("book.json"), b);
		 System.out.println("converting successfully");
		 
	}
}
