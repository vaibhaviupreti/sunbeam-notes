package com.healthcare.tester;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.healthcare.dao.PatientDao;
import com.healthcare.dao.PatientDaoImpl;
import com.healthcare.entities.BloodGroup;
import com.healthcare.entities.Gender;
import com.healthcare.entities.Patient;
import com.healthcare.entities.User;
import com.healthcare.entities.UserRole;
import com.healthcare.utils.HibernateUtils;

public class PatientSignUp {

	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in); SessionFactory sf = HibernateUtils.getSessionFactory()) 
		{
			// create patient dao instance
			PatientDao patientDao = new PatientDaoImpl();
			System.out.println(
					"Enter user details -  firstName,  lastName,  email,  password,  dob,  regAmount,phone");
			// create user object
			User user = new User(sc.next(), sc.next(), sc.next(), sc.next(), LocalDate.parse(sc.next()), sc.nextInt(),
					 sc.next());// user - TRANSIENT
			user.setUserRole(UserRole.ROLE_PATIENT);
			System.out.println("Enter Patient Details -  bloodGroup,  gender,  familyHistory");
			Patient patient = new Patient(BloodGroup.valueOf(sc.next().toUpperCase()),
					Gender.valueOf(sc.next().toUpperCase()), sc.next());
			
			//establish the association patient ---> user
			patient.setUserDetails(user);
			//invoke dao's method
			System.out.println(patientDao.registerNewPatient(patient));

		} // JVM - sf.close() -> DBCP is cleaned up & all db resources are closed.
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
