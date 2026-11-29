package com.employee.dao;

import org.hibernate.*;

import com.employee.pojo.Employee;
import static com.employee.utils.HibernateUtils.getSessionFactory;

public class EmployeeDaoImpl implements EmployeeDao{
	
	@Override
	public String addNeeEmployee(Employee emp) {
		String message = "Adding employee details failed!";
		Session session = getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			session.persist(emp);
			tx.commit();
			 message = "Employee data added successfully with ID: " + emp.getEmployeeId();
		}catch (RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return message;
	}
		
}
