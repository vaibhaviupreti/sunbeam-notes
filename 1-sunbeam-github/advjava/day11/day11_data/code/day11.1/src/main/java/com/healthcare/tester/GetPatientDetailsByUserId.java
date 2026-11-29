package com.healthcare.tester;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.healthcare.dao.PatientDao;
import com.healthcare.dao.PatientDaoImpl;
import com.healthcare.dao.UserDao;
import com.healthcare.dao.UserDaoImpl;
import com.healthcare.entities.Patient;
import com.healthcare.entities.User;
import com.healthcare.entities.UserRole;
import com.healthcare.utils.HibernateUtils;

public class GetPatientDetailsByUserId {

	public static void main(String[] args) {
		try (Scanner sc=new Scanner(System.in);
				SessionFactory sf=HibernateUtils
				.getSessionFactory())  //triggers class loading -> static init block
		{
			//create patient dao instance
			PatientDao patientDao=new PatientDaoImpl();
			System.out.println("Enter user id");
					//call dao's method
			Patient patient = patientDao.getPatientSpecificDetails(sc.nextLong());
			System.out.println(patient);
			System.out.println("User Details -");
			System.out.println(patient.getUserDetails());
	//		System.out.println(patient.getDiagTests().getClass());
	//		System.out.println("Prescribed tests ");
	//		patient.getDiagTests().forEach(System.out::println);
		} //JVM - sf.close() -> DBCP is cleaned up & all db resources are closed.
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
