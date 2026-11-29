package com.employee.dao;

import org.hibernate.*;

import com.employee.dtos.EmployeeDTO;
import com.employee.pojo.Employee;
import com.employee.pojo.EmployementType;
import com.employee.utils.HibernateUtils;

import static com.employee.utils.HibernateUtils.getSessionFactory;

import java.time.LocalDate;
import java.util.List;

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

	@Override
	public Employee GetEmployeeDetailsById(Long empId) {
		Employee emp = null;
		Session session = getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			emp = session.find(Employee.class, empId);
			tx.commit();
		} catch (Exception e) {
			if (tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		
		return emp;
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> empList = null;
		String jpql = "select e from Employee e";
		Session session = getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			empList = session.createQuery(jpql,Employee.class).getResultList();
			tx.commit();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return empList;
	}

	@Override
	public List<EmployeeDTO> fetchEmployeesSpecifics(LocalDate date, String dept) {
		List <EmployeeDTO> dtos = null;
//		Display id , name , salary of all the employees born before specified date and from specific department name
//		String jpql = "select e.employeeId, e.name, e.salary from Employee e where dob<:dte and department=:dept";
		String jpql = "select new com.employee.dtos.EmployeeDTO(e.employeeId, e.name, e.salary) from Employee e where dob<:dte and department=:dept";
		Session session = getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			dtos = session.createQuery(jpql,EmployeeDTO.class)
			.setParameter("dte",date)
			.setParameter("dept", dept)
			.getResultList();
			 tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			throw e;
		}
		return dtos;
	}

	@Override
//	public String updateEmployeeSalary(String name, int salary, int newSalary) {
//		Employee emp = null;
//		String message = "Salary not updated";		
//		String jpql = "select e from Employee e where e.name=:name and e.salary=:salary"; 
//		Session session = getSessionFactory().getCurrentSession();
//		Transaction tx = session.beginTransaction();
//		try {
//			emp = session.createQuery(jpql,Employee.class)
//					.setParameter("name",name)
//					.setParameter("salary",salary)
//					.getSingleResult();
//			//we get the user that exits
//			emp.setSalary(newSalary);
//			message = "Salary updated successfully";		
//			tx.commit();
//			
//			
//		} catch (Exception e) {
//			// TODO: handle exception
//			if(tx!=null) {
//				tx.rollback();
//			}
//			throw e;
//		}
//		return message;
//	}
	
	public String updateEmployeeSalary(String name, int newSalary) {
		Employee emp = null;
		String message = "Salary not updated";		
		String jpql = "select e from Employee e where e.name=:name"; 
		Session session = getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			emp = session.createQuery(jpql,Employee.class)
					.setParameter("name",name)
					.getSingleResult();
			emp.setSalary(newSalary);
			message = "Salary updated successfully";		
			tx.commit();
			
			
		} catch (Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return message;
	}

	@Override
	public String updateSalaryByDeptName(String deptname, int newSalary) {
		String mess = "salary not updated";
		Session session = HibernateUtils.getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		String jpql = "update Employee e set e.salary= e.salary+:sl where e.department=:dept";
		try {
			int countEffectedRows = session.createMutationQuery(jpql)
			.setParameter("sl", newSalary)
			.setParameter("dept", deptname)
			.executeUpdate();
			System.out.println("effected: "+countEffectedRows);
			mess="updated bulk records";
			tx.commit();
			
		} catch (Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return mess;
	}

	@Override
	public String deleteById(EmployementType type) {
		String message = "not deleted!";
		EmployeeDao empDao = new EmployeeDaoImpl();
		Session session = HibernateUtils.getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
//			session.remove(type);
			 String jpql = "delete from Employee e where e.employementType = :role";
		        int deletedCount = session.createMutationQuery(jpql)
		                                  .setParameter("role", type)
		                                  .executeUpdate();
		        System.out.println("delete result: "+deletedCount);
			tx.commit();
			message = "not deleted!";
		} catch (Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return message;
	}
		
}
