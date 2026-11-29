package com.ems.dao;

import java.util.List;

import com.ems.entities.Department;

public interface DepartmentDao {

	List<Department> getAllDepartments();

	Department getDeptDetails(Long deptId);

}
