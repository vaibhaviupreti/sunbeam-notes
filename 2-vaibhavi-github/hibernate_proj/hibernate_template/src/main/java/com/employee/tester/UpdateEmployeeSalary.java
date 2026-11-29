package com.employee.tester;

import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.employee.dao.EmployeeDao;
import com.employee.dao.EmployeeDaoImpl;
import com.employee.utils.HibernateUtils;

public class UpdateEmployeeSalary {
	public static void main(String[] args) {
		try(Scanner sc =new Scanner(System.in);
//				session factory creates heavy weight obj
				SessionFactory sf = HibernateUtils.getSessionFactory()) {
			EmployeeDao empdao = new EmployeeDaoImpl();
//			System.out.println("enter ename, old salary, new salary");
//			System.out.println(empdao.updateEmployeeSalary(sc.next(), sc.nextInt(), sc.nextInt()));;
			
			System.out.println("enter ename, new salary");
			System.out.println(empdao.updateEmployeeSalary(sc.next(), sc.nextInt()));;
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}
