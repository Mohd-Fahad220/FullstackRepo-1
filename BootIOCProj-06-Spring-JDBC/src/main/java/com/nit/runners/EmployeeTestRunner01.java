package com.nit.runners;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.controller.EmployeeController;
import com.nit.model.Employee;

@Component
public class EmployeeTestRunner01 implements CommandLineRunner {
	@Autowired
  private EmployeeController empcontroller;
	@Override
	public void run(String... args) throws Exception {
		
		Employee emp1=new Employee();
		emp1.setEname("fahad");
		emp1.setSalary(60000.0);
		emp1.setDesg("manager");

	 String msg=empcontroller.registerEmp(emp1);	
		System.out.println(msg);
	}

}
