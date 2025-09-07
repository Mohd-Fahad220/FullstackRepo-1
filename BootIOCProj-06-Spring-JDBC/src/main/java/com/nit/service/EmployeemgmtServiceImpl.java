package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.model.Employee;
import com.nit.repository.IEmployeeMmgtDAO;
@Service
public class EmployeemgmtServiceImpl implements IEmployeeMgmtService {
  
	@Autowired    // has a property
	private IEmployeeMmgtDAO empDAO;
	
    @Override
	public String registerEmployee(Employee emp) {
          
		// b logic convert the given desg to upper case
		 emp.setDesg(emp.getDesg().toUpperCase());
	    // use DAO 
		 int count = empDAO.InsertIntoEmp(emp);
		 
		
	return count ==0? "Employee record is not registered (failed)":"employee record succefully inserted";
	}

}
