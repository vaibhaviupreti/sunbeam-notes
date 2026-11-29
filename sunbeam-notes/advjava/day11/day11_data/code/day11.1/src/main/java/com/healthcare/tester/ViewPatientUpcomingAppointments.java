package com.healthcare.tester;

import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.healthcare.dao.AppointmentDao;
import com.healthcare.dao.AppointmentDaoImpl;
import com.healthcare.utils.HibernateUtils;

public class ViewPatientUpcomingAppointments {

	public static void main(String[] args) {
		try (Scanner sc=new Scanner(System.in);
				SessionFactory sf=HibernateUtils
				.getSessionFactory())  //triggers class loading -> static init block
		{
			//create appointment  dao instance
			AppointmentDao appointmentDao=new AppointmentDaoImpl();
			System.out.println("Enter patient id ");
					//call dao's method
			appointmentDao.getPatientUpcomingAppointments(sc.nextLong())
			.forEach(System.out::println);
		} //JVM - sf.close() -> DBCP is cleaned up & all db resources are closed.
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
