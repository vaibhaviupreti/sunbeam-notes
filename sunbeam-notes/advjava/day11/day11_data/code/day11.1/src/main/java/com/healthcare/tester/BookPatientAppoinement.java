package com.healthcare.tester;

import java.time.LocalDateTime;
import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.healthcare.dao.AppointmentDao;
import com.healthcare.dao.AppointmentDaoImpl;
import com.healthcare.utils.HibernateUtils;

public class BookPatientAppoinement {

	public static void main(String[] args) {
		try (Scanner sc=new Scanner(System.in);
				SessionFactory sf=HibernateUtils
				.getSessionFactory())  //triggers class loading -> static init block
		{
			//create appointment  dao instance
			AppointmentDao appointmentDao=new AppointmentDaoImpl();
			System.out.println("Enter doctor id , patient id , AppointmentDateTime(yr-mon-dayThh:mm)");
					//call dao's method
			System.out.println(appointmentDao.bookAppointment(sc.nextLong(),sc.nextLong(),LocalDateTime.parse(sc.next())));
		} //JVM - sf.close() -> DBCP is cleaned up & all db resources are closed.
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
