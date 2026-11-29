package com.employee.dao;

import java.time.LocalDate;
import java.util.List;

import com.employee.dtos.EmployeeDTO;
import com.employee.pojo.Employee;
import com.employee.pojo.EmployementType;

public interface EmployeeDao {
	String addNeeEmployee(Employee emp); //1
//	day 8 assignment
	Employee GetEmployeeDetailsById(Long empId); //2
	List<Employee> getAllEmployees(); //extra
	
//	 3. Display id , name , salary of all the employees born before specified date and from specific department name
//	 i/p - date , department name
//	 o/p - List of selected employees details
//	 Hint -Use DTO
	List<EmployeeDTO> fetchEmployeesSpecifics(LocalDate date, String dept);
	
	 
//	 4. Change employee salary
//	 i/p - employee email , salary increment
//	 o/p - message
//	String updateEmployeeSalary(String name,int salary,int newSalary);
	String updateEmployeeSalary(String name,int newSalary);
//------------------------------------------------------------	
//	5. Increment salary of all employees , from specified depratment
//	i/p - dept name n salary increment in %
//	o/p - message
	String updateSalaryByDeptName(String deptname, int newSalary);
//
//	6. Hard Delete the employees from specified employment type
//	i/p - employment type
//	o/p - message , including how many employees are deleted.
	String deleteById(EmployementType type );

}
