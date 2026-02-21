package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
  
@Component
public class Student {
	
	@Value ("101")
	private int id ;
	
	@Value ("9381493984")
	private long phone;
	@Value("86.8")
	private float marks;
	
	
	// ===== Non-Primitive Object Dependency =====
    @Autowired
    private Course c;
	 public void display() {
		 System.out.println("the id is" +id);
		 System.out.println("the phone number is "+phone);
		 System.out.println("the marks are"+marks);
		 System.out.println("the course : "+c.getCourseName());
	 }
	
	

}
