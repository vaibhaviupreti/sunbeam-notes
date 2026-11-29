package com.employee.tester;

import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.employee.dao.EmployeeDao;
import com.employee.dao.EmployeeDaoImpl;
import com.employee.pojo.EmployementType;
import com.employee.utils.HibernateUtils;

public class DeleteEmployeeByRole {
	public static void main(String[] args) {
		try(Scanner sc =new Scanner(System.in);
				SessionFactory sf = HibernateUtils.getSessionFactory()) {
			EmployeeDao empdao = new EmployeeDaoImpl();			
			System.out.println("enter Employee Role: ");
			System.out.println(empdao.deleteById(EmployementType.valueOf(sc.next().toUpperCase())));;
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}
