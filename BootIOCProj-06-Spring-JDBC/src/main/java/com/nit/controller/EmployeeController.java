package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nit.model.Employee;
import com.nit.service.IEmployeeMgmtService;

@Controller
public class EmployeeController{
	
	@Autowired
	private IEmployeeMgmtService empService;
	
	public String registerEmp(Employee emp) {
		System.out.println(" Employee Controller Register employee Deltails\n");
		String msg = empService.registerEmployee(emp);
		return msg;
	}

}
