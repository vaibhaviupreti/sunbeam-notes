package com.healthcare.tester;

import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.healthcare.dao.DoctorDao;
import com.healthcare.dao.DoctorDaoImpl;
import com.healthcare.entities.Doctor;
import com.healthcare.utils.HibernateUtils;

public class GetDoctorDetailsByDoctorId2 {

	public static void main(String[] args) {
		try (Scanner sc=new Scanner(System.in);
				SessionFactory sf=HibernateUtils
				.getSessionFactory())  //triggers class loading -> static init block
		{
			//create doctor dao instance
			DoctorDao doctorDao=new DoctorDaoImpl();
			System.out.println("Enter doctor id");
					//call dao's method
			Doctor doctor = doctorDao.getDoctorDetailsByDoctorId2(sc.nextLong());
			System.out.println(doctor);
			System.out.println("All appointments - ");
			doctor.getAppointments().forEach(System.out::println);


		} //JVM - sf.close() -> DBCP is cleaned up & all db resources are closed.
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
