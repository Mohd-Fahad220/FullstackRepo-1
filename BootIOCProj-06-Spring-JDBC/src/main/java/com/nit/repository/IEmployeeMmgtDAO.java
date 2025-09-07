package com.nit.repository;


import java.util.List;

import com.nit.model.Employee;

public interface IEmployeeMmgtDAO {

	public int InsertIntoEmp(Employee emp);
	
	public List<Employee> selectEmployeesByDesg(String desg1,String desg2,String desg3);
}
