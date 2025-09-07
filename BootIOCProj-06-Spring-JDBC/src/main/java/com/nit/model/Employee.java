package com.nit.model;

import io.micrometer.common.lang.NonNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
	
	private Integer eid;
	
	@NonNull
	private String ename;
	@NonNull
	private Double salary;
    @NonNull 
	private String desg;
	
	private Double grossSal;
	private Double netSal;
	

}
