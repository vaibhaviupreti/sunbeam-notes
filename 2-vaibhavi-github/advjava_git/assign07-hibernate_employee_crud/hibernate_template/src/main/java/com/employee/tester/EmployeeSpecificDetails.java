package com.employee.tester;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.employee.dao.EmployeeDao;
import com.employee.dao.EmployeeDaoImpl;
import com.employee.utils.HibernateUtils;

public class EmployeeSpecificDetails {
	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in);
				SessionFactory sf = HibernateUtils.getSessionFactory();) {
			EmployeeDao empDao = new EmployeeDaoImpl();
			System.out.println("Display   id , name , salary of all the employees born before specified date and from specific department name. Enter date and department number: ");
			System.out.println("employee id , name , salary "+empDao.fetchEmployeesSpecifics(LocalDate.parse(sc.next()), sc.next()));;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
