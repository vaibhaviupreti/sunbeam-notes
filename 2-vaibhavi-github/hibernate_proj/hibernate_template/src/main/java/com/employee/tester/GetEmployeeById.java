package com.employee.tester;

import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.employee.dao.EmployeeDao;
import com.employee.dao.EmployeeDaoImpl;
import com.employee.pojo.Employee;
import com.employee.utils.HibernateUtils;

public class GetEmployeeById {
public static void main(String[] args) {
	try (Scanner sc = new Scanner(System.in);
         SessionFactory sf = HibernateUtils.getSessionFactory();){
		EmployeeDao empDao = new EmployeeDaoImpl();
		System.out.println("enter user id you want to search: ");
		Employee e1 =  empDao.GetEmployeeDetailsById(sc.nextLong());
		System.out.println("user details"+e1);
	} catch (Exception e) {
		e.printStackTrace();
	}
}
}
