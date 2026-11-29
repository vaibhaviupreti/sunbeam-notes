package com.ems.service;

import java.util.List;

import com.ems.entities.Department;

public interface DepartmentService {
	List<Department> getAllDepartments();

	Department getDepartmentDetails(Long deptId);

	String updateDetails(Long deptId, String name, String location);
}
