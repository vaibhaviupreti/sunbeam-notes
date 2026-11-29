package com.employee.tester;

import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.employee.dao.EmployeeDao;
import com.employee.dao.EmployeeDaoImpl;
import com.employee.utils.HibernateUtils;

public class GetAllEmployees {
public static void main(String[] args) {
	try (Scanner sc = new Scanner(System.in);
			SessionFactory sf = HibernateUtils.getSessionFactory()){
		EmployeeDao empDao = new EmployeeDaoImpl();
		System.out.println("All employees from DB: "+ empDao.getAllEmployees());
	} catch (Exception e) {
		e.printStackTrace();
	}
}
}
