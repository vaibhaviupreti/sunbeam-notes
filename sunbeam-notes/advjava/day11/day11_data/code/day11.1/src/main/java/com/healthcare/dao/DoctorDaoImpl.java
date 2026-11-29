package com.healthcare.dao;

import static com.healthcare.utils.HibernateUtils.getSessionFactory;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.healthcare.entities.Doctor;

public class DoctorDaoImpl implements DoctorDao {

	@Override
	public Doctor getDoctorDetailsByDoctorId(Long docId) {
		Doctor doctor=null;
		//1. Get Session from SessionFactory
		Session session=getSessionFactory().getCurrentSession();
		//2. Begin Tx
		Transaction tx=session.beginTransaction();
		try {
			doctor=session.find(Doctor.class, docId);
			tx.commit();
		} catch (RuntimeException e) {
			if(tx != null)
				tx.rollback();
			//inform caller - by re throwing the same exception
			throw e;
		}
		return doctor;
	}
	
	@Override
	public Doctor getDoctorDetailsByDoctorId2(Long docId) {
		Doctor doctor=null;
		String jpql="select d from Doctor d left join fetch d.appointments where d.id=:did";
		//1. Get Session from SessionFactory
		Session session=getSessionFactory().getCurrentSession();
		//2. Begin Tx
		Transaction tx=session.beginTransaction();
		try {
	//		doctor=session.find(Doctor.class, docId);//select - doctors
			//doctor : PERSISTENT
			//Hint - by accessing size of the collection
	//		doctor.getAppointments().size(); //select - appointments
			doctor=session.createQuery(jpql, Doctor.class)
					.setParameter("did",docId)
					.getSingleResult();
			tx.commit();
		} catch (RuntimeException e) {
			if(tx != null)
				tx.rollback();
			//inform caller - by re throwing the same exception
			throw e;
		}
		return doctor;
	}

}
