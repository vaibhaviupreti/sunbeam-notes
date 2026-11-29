package com.ems.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ems.entities.Department;

import jakarta.persistence.EntityManager;

@Repository
public class DepartmentDaoImpl implements DepartmentDao {
	//depcy
	@Autowired
	private EntityManager entityManager;

	@Override
	public List<Department> getAllDepartments() {
		String jpql="select d from Department d";
		return entityManager.createQuery(jpql,Department.class)
				.getResultList();
	}

	@Override
	public Department getDeptDetails(Long deptId) {
		// TODO Auto-generated method stub
		return entityManager.find(Department.class, deptId);
				
	}
	

}
