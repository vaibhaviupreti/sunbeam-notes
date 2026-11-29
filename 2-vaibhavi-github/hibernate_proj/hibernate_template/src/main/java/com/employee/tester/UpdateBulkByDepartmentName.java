package com.employee.tester;

import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.employee.dao.EmployeeDao;
import com.employee.dao.EmployeeDaoImpl;
import com.employee.utils.HibernateUtils;

public class UpdateBulkByDepartmentName {
	public static void main(String[] args) {
		EmployeeDao eDao = new EmployeeDaoImpl();
		
		try(Scanner sc = new Scanner(System.in);
				SessionFactory sf = HibernateUtils.getSessionFactory();) {
			System.out.println("enter dept and new sal: ");
		eDao.updateSalaryByDeptName(sc.next(), sc.nextInt());	
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}
