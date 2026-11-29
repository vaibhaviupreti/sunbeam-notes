package com.employee.tester;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.employee.dao.EmployeeDao;
import com.employee.dao.EmployeeDaoImpl;
import com.employee.pojo.Employee;
import com.employee.pojo.EmployeeRole;
import com.employee.pojo.EmployementType;
import com.employee.utils.HibernateUtils;

public class AddEmployeeDetails {
	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in);
				SessionFactory sf=HibernateUtils
				.getSessionFactory()
				) {
				EmployeeDao empDao = new EmployeeDaoImpl();
				System.err.println("enter val...");
//				Employee newEmpl = new Employee(sc.next(), sc.next(), EmployeeRole.valueOf(sc.next().toUpperCase()), LocalDate.parse(sc.next()), sc.next());
//				String name, int salary, EmployementType employementType, LocalDate dob, String department
				Employee newEmpl = new Employee(
					    sc.next(),              // Name (String)
					    sc.nextInt(),           // Salary (int) -> Changed from sc.next()
					    EmployementType.valueOf(sc.next().toUpperCase()), // Enum -> Changed from EmployeeRole
					    LocalDate.parse(sc.next()), // DOB
					    sc.next()               // Department
					);
				System.out.println(empDao.addNeeEmployee(newEmpl));
			
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}
