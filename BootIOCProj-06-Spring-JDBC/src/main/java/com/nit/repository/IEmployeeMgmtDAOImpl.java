package com.nit.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nit.model.Employee;

@Repository
public class IEmployeeMgmtDAOImpl implements IEmployeeMmgtDAO {

	@Autowired
	private DataSource ds;
	
	private static String INSERT_EMP_QUERRY=
		"INSERT INTO EMPLOYEES(EMPID,EMPNAME,SALARY,DESG) VALUES(empSequence.nextVal,?,?,?)";

	private static String SELECT_EMP_QUERRY_BY_DESG=
		"SELECT * FROM EMPLOYEES WHERE DESG IN(?,?,?) ORDER BY SALARY";	

	@Override
	public int InsertIntoEmp(Employee emp) {		
		int count=0;
		
		try(// get pooled jdbc con obj
				Connection con=ds.getConnection();
			// create preparedStatement obj
				PreparedStatement ps=con.prepareStatement(INSERT_EMP_QUERRY);
			 ){
			
			// set the values to query param
			   ps.setString(1, emp.getEname());
			   ps.setDouble(2, emp.getSalary());
			   ps.setString(3, emp.getDesg());
			// execute the query  
			   count= ps.executeUpdate();
			   
			
		}catch(SQLException se) {
			se.printStackTrace();
		  }
		
    return count;	
	}

	@Override
	public List<Employee> selectEmployeesByDesg(String desg1, String desg2, String desg3) {
        List<Employee> list=null;
		
		try(Connection con=ds.getConnection();  // getting jdbc pooled connection objs
			PreparedStatement ps=con.prepareStatement(SELECT_EMP_QUERRY_BY_DESG); // prepare stmt obj
				){
			// set values to querry param
			ps.setString(1, desg1);
			ps.setString(2, desg2);
			ps.setString(3, desg3);
			
			// execute the query
	      try(ResultSet rs=ps.executeQuery();){
	    	list= new ArrayList();
	    // copy each resultSet obj record to employee class obj
	    	while(rs.next()) {
	    		Employee emp= new Employee();
                 
	    		emp.setEid(rs.getInt(1));
	    		emp.setEname(rs.getNString(2));
	            emp.setSalary(rs.getDouble(3)) ;
	            emp.setDesg(rs.getString(4));
	          list.add(emp);
	    	}// while
	    	
	    	  
	      }catch(Exception e) {
	    	  e.printStackTrace();
	      }

			
			
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		 }
		
		return list;
	}
			
	
}
