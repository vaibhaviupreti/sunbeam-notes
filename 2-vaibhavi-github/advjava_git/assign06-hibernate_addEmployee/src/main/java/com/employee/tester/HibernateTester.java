package com.employee.tester;

import org.hibernate.SessionFactory;

import com.employee.utils.HibernateUtils;

public class HibernateTester {
public static void main(String[] args) {
	try(SessionFactory sf = HibernateUtils.getSessionFactory()) {
		System.out.println("hibernate is up and running..");
		
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
}
}
